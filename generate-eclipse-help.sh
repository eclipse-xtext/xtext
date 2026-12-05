#!/usr/bin/env bash

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

usage() {
  cat <<'EOF'
Usage: ./generate-eclipse-help.sh

Generate org.eclipse.xtext.doc and org.eclipse.xtend.doc in the Docker image
used by ../xtext-website/Jenkinsfile.

Environment:
  XTEXT_WEBSITE_ROOT    Path to the xtext-website checkout
  XTEXT_DOCS_IMAGE      Override the image read from Jenkinsfile
  XTEXT_DOCS_PLATFORM   Docker platform (default: linux/amd64)
EOF
}

if [[ "${1:-}" == "--help" || "${1:-}" == "-h" ]]; then
  usage
  exit 0
fi

if [[ "$#" -ne 0 ]]; then
  usage >&2
  exit 2
fi

if [[ "${XTEXT_DOCS_IN_CONTAINER:-}" == "1" ]]; then
  XTEXT_ROOT="${XTEXT_ROOT:-$SCRIPT_DIR}"
  WEBSITE_ROOT="${XTEXT_WEBSITE_ROOT:-"$XTEXT_ROOT/../xtext-website"}"

  work_root="$(mktemp -d)"
  stage_dir=
  destination=
  destination_backup=

  # shellcheck disable=SC2329
  cleanup() {
    if [[ -n "$destination_backup" && -e "$destination_backup" &&
          -n "$destination" && ! -e "$destination" ]]; then
      mv "$destination_backup" "$destination"
    fi
    if [[ -n "$stage_dir" && -e "$stage_dir" ]]; then
      rm -rf "$stage_dir"
    fi
    rm -rf "$work_root"
  }
  trap cleanup EXIT

  generate_help() {
    local module="$1"
    local website="$2"
    local site_copy
    local site_output
    local staged_contents
    local css
    local css_asset
    local css_assets

    destination="$XTEXT_ROOT/$module/contents"
    stage_dir="$(mktemp -d "$XTEXT_ROOT/$module/.eclipse-help.XXXXXX")"
    staged_contents="$stage_dir/contents"
    site_copy="$work_root/$(basename "$website")"

    mkdir -p "$staged_contents" "$site_copy"
    cp -a "$website/." "$site_copy/"
    rm -rf "$site_copy/_site"
    cp "$site_copy/_layouts/documentation-eclipse.html" \
      "$site_copy/_layouts/documentation.html"

    (
      cd "$site_copy"
      bundle exec jekyll build
    )

    site_output="$site_copy/_site/documentation"
    if [[ ! -d "$site_output" || ! -f "$site_output/index.html" ]]; then
      echo "Jekyll did not generate the expected documentation output in $site_output." >&2
      exit 1
    fi
    cp -a "$site_output/." "$staged_contents/"

    for css in book.css code.css; do
      if [[ -f "$destination/$css" && ! -e "$staged_contents/$css" ]]; then
        cp -p "$destination/$css" "$staged_contents/$css"
      fi
      if [[ -f "$staged_contents/$css" ]]; then
        css_assets="$stage_dir/$css.assets"
        grep -oE "url\\([[:space:]]*['\"]?[^'\")]+['\"]?[[:space:]]*\\)" \
          "$staged_contents/$css" |
          sed -E "s/^url\\([[:space:]]*['\"]?//; s/['\"]?[[:space:]]*\\)$//" \
          > "$css_assets" || true
        while IFS= read -r css_asset; do
          case "$css_asset" in
            http:*|https:*|data:*|/*) continue ;;
          esac
          if [[ -f "$destination/$css_asset" &&
                ! -e "$staged_contents/$css_asset" ]]; then
            mkdir -p "$staged_contents/$(dirname "$css_asset")"
            cp -p "$destination/$css_asset" "$staged_contents/$css_asset"
          fi
        done < "$css_assets"
      fi
    done

    (
      cd "$stage_dir"
      java -jar "$XTEXT_ROOT/releng/gen_toc.jar" "$site_copy/documentation"
    )
    if [[ ! -s "$staged_contents/toc.xml" ]]; then
      echo "TOC generation did not create $staged_contents/toc.xml." >&2
      exit 1
    fi

    destination_backup="$stage_dir/previous-contents"
    if [[ -e "$destination" ]]; then
      mv "$destination" "$destination_backup"
    fi
    mv "$staged_contents" "$destination"
    rm -rf "$destination_backup"
    destination_backup=
    rm -rf "$stage_dir"
    stage_dir=
    destination=
  }

  generate_help org.eclipse.xtext.doc "$WEBSITE_ROOT/xtext-website"
  generate_help org.eclipse.xtend.doc "$WEBSITE_ROOT/xtend-website"
  exit 0
fi

XTEXT_ROOT="$(cd "$SCRIPT_DIR" && pwd -P)"
WEBSITE_ROOT="$(cd "${XTEXT_WEBSITE_ROOT:-"$XTEXT_ROOT/../xtext-website"}" && pwd -P)"

if ! command -v docker >/dev/null 2>&1; then
  echo "Docker is required to generate Eclipse help." >&2
  exit 1
fi

if ! [[ -f "$WEBSITE_ROOT/Jenkinsfile" ]]; then
  echo "Cannot find xtext-website checkout at $WEBSITE_ROOT." >&2
  exit 1
fi

IMAGE="${XTEXT_DOCS_IMAGE:-}"
if [[ -z "$IMAGE" ]]; then
  IMAGE="$(
    awk '$1 == "image:" { print $2; exit }' "$WEBSITE_ROOT/Jenkinsfile"
  )"
fi

if [[ -z "$IMAGE" ]]; then
  echo "Cannot determine the build image from $WEBSITE_ROOT/Jenkinsfile." >&2
  exit 1
fi

exec docker run --rm \
  --platform "${XTEXT_DOCS_PLATFORM:-linux/amd64}" \
  --user "$(id -u):$(id -g)" \
  --env HOME=/tmp \
  --env XTEXT_DOCS_IN_CONTAINER=1 \
  --env XTEXT_ROOT=/workspace/xtext \
  --env XTEXT_WEBSITE_ROOT=/workspace/xtext-website \
  --mount "type=bind,src=$XTEXT_ROOT,dst=/workspace/xtext" \
  --mount "type=bind,src=$WEBSITE_ROOT,dst=/workspace/xtext-website" \
  --workdir /workspace/xtext \
  --entrypoint /bin/bash \
  "$IMAGE" \
  /workspace/xtext/generate-eclipse-help.sh

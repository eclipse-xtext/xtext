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

  layout=
  layout_backup=
  layout_backup_ready=0
  cleanup_layout() {
    if [[ "$layout_backup_ready" == "1" && -n "$layout_backup" && -f "$layout_backup" && -n "$layout" ]]; then
      mv "$layout_backup" "$layout"
      layout_backup_ready=0
    fi
    if [[ -n "$layout_backup" && -f "$layout_backup" ]]; then
      rm -f "$layout_backup"
    fi
  }
  trap cleanup_layout EXIT

  generate_help() {
    local module="$1"
    local website="$2"
    local destination="$XTEXT_ROOT/$module/contents"
    local source
    local relative

    layout="$website/_layouts/documentation.html"
    layout_backup="$(mktemp)"
    cp -p "$layout" "$layout_backup"
    layout_backup_ready=1
    cp "$website/_layouts/documentation-eclipse.html" "$layout"

    (
      cd "$website"
      bundle exec jekyll build
    )

    (
      cd "$XTEXT_ROOT/$module"
      java -jar "$XTEXT_ROOT/releng/gen_toc.jar" "$website/documentation"
    )

    while IFS= read -r -d '' source; do
      relative="${source#"$website/_site/documentation/"}"
      mkdir -p "$destination/$(dirname "$relative")"
      cp "$source" "$destination/$relative"
    done < <(
      find "$website/_site/documentation" -type f \
        \( -name '*.html' -o -name '*.png' -o -name '*.gif' -o -name '*.jpg' \) -print0
    )

    cleanup_layout
    layout=
    layout_backup=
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

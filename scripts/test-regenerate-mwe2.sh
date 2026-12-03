#!/usr/bin/env bash

set -euo pipefail

SCRIPT="${1:-$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)/regenerate-mwe2.sh}"
TEST_DIR="$(mktemp -d "${TMPDIR:-/tmp}/xtext-regenerate-test.XXXXXX")"
trap 'rm -rf "$TEST_DIR"' EXIT

mkdir -p "$TEST_DIR/jdk/bin"
cat > "$TEST_DIR/jdk/bin/javac" <<'EOF'
#!/usr/bin/env bash
exit 0
EOF
cat > "$TEST_DIR/jdk/bin/java" <<'EOF'
#!/usr/bin/env bash
set -euo pipefail
while [[ "$1" != "-cp" ]]; do shift; done
IFS=: read -r -a entries <<< "$2"
failed=0
for resource in \
  'org/eclipse/xtext/xbase/Xbase.xtext' \
  'org/example/Imported.mwe2'; do
  found=false
  for entry in "${entries[@]}"; do
    if [[ -f "$entry/$resource" ]]; then
      found=true
      if [[ "$(cat "$entry/$resource")" != "current" ]]; then
        echo "Stale resource: $resource" >&2
        failed=1
      fi
      break
    fi
  done
  if [[ "$found" == false ]]; then
    echo "Missing resource: $resource" >&2
    failed=1
  fi
done
exit "$failed"
EOF
chmod +x "$TEST_DIR/jdk/bin/java" "$TEST_DIR/jdk/bin/javac"

failed=0
for name in 'normal' 'checkout (worktree) [1] & more'; do
  root="$TEST_DIR/$name"
  mkdir -p "$root/org.eclipse.xtext.relengutil/target/classes" \
    "$root/org.eclipse.xtext.xbase/src/org/eclipse/xtext/xbase" \
    "$root/org.eclipse.xtext.xbase/target/classes/org/eclipse/xtext/xbase" \
    "$root/other.project/src/org/example" \
    "$root/other.project/target/classes/org/example" \
    "$root/org.eclipse.xtext.xtext.ui.examples/projects"
  cp "$SCRIPT" "$root/regenerate-mwe2.sh"
  cat > "$root/mvnw" <<'EOF'
#!/usr/bin/env bash
for arg in "$@"; do
  case "$arg" in
    -Dmdep.outputFile=*) : > "${arg#*=}" ;;
  esac
done
EOF
  chmod +x "$root/mvnw"
  printf 'current\n' > "$root/org.eclipse.xtext.xbase/src/org/eclipse/xtext/xbase/Xbase.xtext"
  printf 'stale\n' > "$root/org.eclipse.xtext.xbase/target/classes/org/eclipse/xtext/xbase/Xbase.xtext"
  printf 'current\n' > "$root/other.project/src/org/example/Imported.mwe2"
  printf 'stale\n' > "$root/other.project/target/classes/org/example/Imported.mwe2"
  if ! JAVA_HOME="$TEST_DIR/jdk" bash "$root/regenerate-mwe2.sh" xbase; then
    echo "Failed for checkout: $name" >&2
    failed=1
  fi
done
exit "$failed"

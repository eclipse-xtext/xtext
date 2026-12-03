#!/usr/bin/env bash

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GENERATOR_DEPENDENCIES="$ROOT/org.eclipse.xtext.xtext.generator.dependencies"
MWE2_CLASSPATH_FILE="$(mktemp "${TMPDIR:-/tmp}/xtext-mwe2-classpath.XXXXXX")"
MWE2_WORK_DIR="$(mktemp -d "${TMPDIR:-/tmp}/xtext-mwe2-work.XXXXXX")"

cleanup() {
  rm -f "$MWE2_CLASSPATH_FILE"
  rm -rf "$MWE2_WORK_DIR"
}
trap cleanup EXIT

WORKFLOWS=(
  "xbase|org.eclipse.xtext.relengutil|src/org/eclipse/xtext/relengutil/GenerateAllXbase.mwe2"
  "examples|org.eclipse.xtext.relengutil|src/org/eclipse/xtext/relengutil/GenerateAllExamples.mwe2"
  "core-tests|org.eclipse.xtext.tests|src/org/eclipse/xtext/GenerateAllTestLanguages.mwe2"
  "extras-tests|org.eclipse.xtext.extras.tests|src/org/eclipse/xtext/GenerateAllTestLanguages.mwe2"
  "common-types-tests|org.eclipse.xtext.common.types.tests|src/org/eclipse/xtext/common/types/xtext/ui/GenerateTypesTestLanguages.mwe2"
  "common-types-eclipse-tests|org.eclipse.xtext.common.types.eclipse.tests|src/org/eclipse/xtext/common/types/xtext/ui/GenerateTypesTestLanguages.mwe2"
  "testlanguages|org.eclipse.xtext.testlanguages|src/org/eclipse/xtext/testlanguages/GenerateTestLanguages.mwe2"
  "xbase-testlanguages|org.eclipse.xtext.xbase.testlanguages|src/org/eclipse/xtext/xbase/testlanguages/GenerateXbaseTestLanguages.mwe2"
  "ide-testlanguages|org.eclipse.xtext.ide.tests|testlang-src/org/eclipse/xtext/ide/tests/testlanguage/GenerateTestLanguage.mwe2"
  "builder-tests|org.eclipse.xtext.builder.tests|src/org/eclipse/xtext/builder/tests/GenerateBuilderTestLanguages.mwe2"
  "builder-standalone-tests|org.eclipse.xtext.builder.standalone.tests|src/org/eclipse/xtext/builder/tests/GenerateBuilderTestLanguages.mwe2"
  "ui-tests|org.eclipse.xtext.ui.tests|src/org/eclipse/xtext/ui/tests/GenerateTestLanguages.mwe2"
  "xtext-ui-test-grammar|org.eclipse.xtext.xtext.ui.tests|generator/org/eclipse/xtext/xtext/ui/ecore2xtext/GenerateEcore2XtextTestGrammar.mwe2"
  "xtext-ui-tests|org.eclipse.xtext.xtext.ui.tests|src/org/eclipse/xtext/xtext/ui/GenerateTestLanguages.mwe2"
)

usage() {
  echo "Run Xtext's MWE2 language regeneration workflows."
  echo ""
  echo "The reactor must be built first, for example:"
  echo "  ./full-build.sh --no-tests"
  echo ""
  echo "Use JDK 21 via JAVA_HOME to match the committed Xtend lexer tables."
  echo "Newer JDKs may generate different Unicode character classes."
  echo ""
  echo "Usage: ./regenerate-mwe2.sh [--local-repository=PATH] [workflow ...]"
  echo "       ./regenerate-mwe2.sh --list"
  echo ""
  echo "With no workflow arguments, all workflows are run."
}

list_workflows() {
  local entry
  for entry in "${WORKFLOWS[@]}"; do
    echo "${entry%%|*}"
  done
}

LOCAL_REPOSITORY=
SELECTIONS=
while (( $# > 0 )); do
  case "$1" in
    -h | --help)
      if (( $# != 1 )); then
        echo "--help cannot be combined with other arguments." >&2
        exit 1
      fi
      usage
      exit
      ;;
    --list)
      if (( $# != 1 )); then
        echo "--list cannot be combined with other arguments." >&2
        exit 1
      fi
      list_workflows
      exit
      ;;
    --local-repository=*)
      if [[ -n "$LOCAL_REPOSITORY" ]]; then
        echo "Only one --local-repository can be specified." >&2
        exit 1
      fi
      LOCAL_REPOSITORY="${1#*=}"
      if [[ -z "$LOCAL_REPOSITORY" ]]; then
        echo "--local-repository requires a path." >&2
        exit 1
      fi
      ;;
    --*)
      echo "Unknown option: $1" >&2
      usage >&2
      exit 1
      ;;
    *)
      case " $SELECTIONS " in
        *" $1 "*) ;;
        *) SELECTIONS="$SELECTIONS $1" ;;
      esac
      ;;
  esac
  shift
done

if [[ -n "$SELECTIONS" ]]; then
  for selection in $SELECTIONS; do
    found=false
    for entry in "${WORKFLOWS[@]}"; do
      if [[ "$selection" == "${entry%%|*}" ]]; then
        found=true
        break
      fi
    done
    if [[ "$found" == false ]]; then
      echo "Unknown workflow: $selection" >&2
      usage >&2
      exit 1
    fi
  done
fi

for entry in "${WORKFLOWS[@]}"; do
  IFS='|' read -r name project _ <<< "$entry"
  if [[ -n "$SELECTIONS" && " $SELECTIONS " != *" $name "* ]]; then
    continue
  fi
  if [[ ! -d "$ROOT/$project/target/classes" &&
        ! -d "$ROOT/$project/target/test-classes" ]]; then
    echo "Missing reactor output for $project. Run ./full-build.sh --no-tests first." >&2
    exit 1
  fi
done

cd "$ROOT"
if [[ -n "$LOCAL_REPOSITORY" ]]; then
  ./mvnw -q -f "$GENERATOR_DEPENDENCIES" \
    "-Dmaven.repo.local=$LOCAL_REPOSITORY" \
    dependency:build-classpath \
    -DincludeScope=compile \
    "-Dmdep.outputFile=$MWE2_CLASSPATH_FILE"
else
  ./mvnw -q -f "$GENERATOR_DEPENDENCIES" dependency:build-classpath \
    -DincludeScope=compile \
    "-Dmdep.outputFile=$MWE2_CLASSPATH_FILE"
fi

TARGET_CLASSES="$(find "$ROOT" -type d -path '*/target/classes' -print \
  | sort \
  | awk 'NR > 1 { printf ":" } { printf "%s", $0 }')"
TARGET_TEST_CLASSES="$(find "$ROOT" -type d -path '*/target/test-classes' -print \
  | sort \
  | awk 'NR > 1 { printf ":" } { printf "%s", $0 }')"
EXAMPLE_SOURCES="$(find "$ROOT/org.eclipse.xtext.xtext.ui.examples/projects" \
  -type d -path '*/src' -print \
  | sort \
  | awk 'NR > 1 { printf ":" } { printf "%s", $0 }')"
# MWE2 modules and Xbase grammars are resolved from the classpath. Put source
# folders first so edits are used instead of stale copies in target/classes.
MWE2_SOURCES="$(find . -name '*.mwe2' \
  -not -path '*/target/*' \
  -not -path '*/testdata/*' \
  -not -path './org.eclipse.xtext.xtext.ui.examples/*' -print \
  | sed -E 's|^\./([^/]+/[^/]+)/.*|\1|' \
  | sort -u \
  | while IFS= read -r source; do printf '%s/%s\n' "$ROOT" "$source"; done \
  | awk 'NR > 1 { printf ":" } { printf "%s", $0 }')"
CLASSPATH="$MWE2_SOURCES:$ROOT/org.eclipse.xtext.xbase/src:$TARGET_CLASSES:$TARGET_TEST_CLASSES:$EXAMPLE_SOURCES:$(cat "$MWE2_CLASSPATH_FILE")"
# Use the same JDK as the Maven wrapper.
if [[ -n "${JAVA_HOME:-}" ]]; then
  JAVA="$JAVA_HOME/bin/java"
  JAVAC="$JAVA_HOME/bin/javac"
else
  JAVA=java
  JAVAC=javac
fi
# The workflow projects use ISO-8859-1, like their Eclipse launches.
# Tools such as JFlex read generated files with the default charset,
# which is UTF-8 since Java 18.
JAVA_ARGS=(
  -Xmx2g
  -Dfile.encoding=ISO-8859-1
)

for entry in "${WORKFLOWS[@]}"; do
  IFS='|' read -r name project workflow <<< "$entry"

  if [[ -n "$SELECTIONS" && " $SELECTIONS " != *" $name "* ]]; then
    continue
  fi

  echo "==> $name"
  cd "$ROOT/$project"
  # Several projects define modules with the same name, such as
  # CommonTestLanguagesFragments. The workflow's own source folder wins.
  workflow_classpath="$ROOT/$project/${workflow%%/*}:$CLASSPATH"
  if [[ "$name" == "xbase" ]]; then
    generator_classes="$MWE2_WORK_DIR/xtend-generator"
    mkdir -p "$generator_classes"
    "$JAVAC" \
      -cp "$CLASSPATH" \
      -d "$generator_classes" \
      "$ROOT"/org.eclipse.xtend.core/generator/org/eclipse/xtend/core/parser/*.java \
      "$ROOT"/org.eclipse.xtend.core/generator-xtend-gen/org/eclipse/xtend/core/parser/*.java \
      "$ROOT"/org.eclipse.xtext.xbase/generator/org/eclipse/xtext/xbase/GenerateXbase.java
    workflow_classpath="$generator_classes:$workflow_classpath"
  elif [[ "$name" == "xtext-ui-test-grammar" ]]; then
    generator_classes="$MWE2_WORK_DIR/xtext-ui-test-generator"
    mkdir -p "$generator_classes"
    "$JAVAC" \
      -cp "$CLASSPATH" \
      -d "$generator_classes" \
      generator/org/eclipse/xtext/xtext/ui/ecore2xtext/Ecore2XtextGenerator.java
    workflow_classpath="$generator_classes:$workflow_classpath"
  fi
  "$JAVA" "${JAVA_ARGS[@]}" \
    -cp "$workflow_classpath" \
    org.eclipse.emf.mwe2.launch.runtime.Mwe2Launcher \
    "$workflow"
done

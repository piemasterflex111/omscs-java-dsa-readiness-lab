#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
BUILD_MAIN="$PROJECT_ROOT/build/main"
BUILD_TEST="$PROJECT_ROOT/build/test"
JUNIT_JAR="${JUNIT_JAR:-}"

rm -rf "$PROJECT_ROOT/build"
mkdir -p "$BUILD_MAIN" "$BUILD_TEST"

mapfile -d '' MAIN_SOURCES < <(find "$PROJECT_ROOT/src/main/java" -name '*.java' -print0 | sort -z)
if (( ${#MAIN_SOURCES[@]} == 0 )); then
  echo "error: no main Java sources found" >&2
  exit 1
fi
javac --release 17 -Xlint:all -d "$BUILD_MAIN" "${MAIN_SOURCES[@]}"
echo "Compiled ${#MAIN_SOURCES[@]} main source files."

if [[ -n "$JUNIT_JAR" ]]; then
  mapfile -d '' TEST_SOURCES < <(find "$PROJECT_ROOT/src/test/java" -name '*.java' -print0 | sort -z)
  if (( ${#TEST_SOURCES[@]} == 0 )); then
    echo "error: no test Java sources found" >&2
    exit 1
  fi
  javac --release 17 -Xlint:all -cp "$JUNIT_JAR:$BUILD_MAIN" -d "$BUILD_TEST" "${TEST_SOURCES[@]}"
  echo "Compiled ${#TEST_SOURCES[@]} test source files."
fi

#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
VERSION="${JUNIT_VERSION:-1.10.2}"
CACHE_DIR="$PROJECT_ROOT/.cache/junit"
JAR="$CACHE_DIR/junit-platform-console-standalone-$VERSION.jar"
URL="https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$VERSION/junit-platform-console-standalone-$VERSION.jar"

mkdir -p "$CACHE_DIR"
if [[ ! -s "$JAR" ]]; then
  echo "Downloading JUnit Platform Console $VERSION..." >&2
  if command -v curl >/dev/null 2>&1; then
    curl --fail --location --retry 3 --output "$JAR.tmp" "$URL"
  elif command -v wget >/dev/null 2>&1; then
    wget --tries=3 --output-document="$JAR.tmp" "$URL"
  else
    echo "error: curl or wget is required to download JUnit" >&2
    exit 1
  fi
  mv "$JAR.tmp" "$JAR"
fi
printf '%s
' "$JAR"

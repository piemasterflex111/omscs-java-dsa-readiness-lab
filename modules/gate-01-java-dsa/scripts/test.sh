#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
JUNIT_JAR="$(bash "$SCRIPT_DIR/bootstrap_junit.sh")"

JUNIT_JAR="$JUNIT_JAR" bash "$SCRIPT_DIR/compile.sh"
java -jar "$JUNIT_JAR" execute   --class-path "$PROJECT_ROOT/build/main:$PROJECT_ROOT/build/test"   --scan-class-path   --fail-if-no-tests   --details=tree

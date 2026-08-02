#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
REPO_ROOT="$(cd "$PROJECT_ROOT/../.." && pwd)"

required=(
  "$PROJECT_ROOT/README.md"
  "$PROJECT_ROOT/CLOSED_BOOK_ASSESSMENT.md"
  "$PROJECT_ROOT/RUBRIC.md"
  "$PROJECT_ROOT/PROGRESS.csv"
  "$PROJECT_ROOT/EVIDENCE.md"
  "$PROJECT_ROOT/scripts/compile.sh"
  "$PROJECT_ROOT/scripts/test.sh"
)
for path in "${required[@]}"; do
  [[ -f "$path" ]] || { echo "missing required file: $path" >&2; exit 1; }
done

main_count=$(find "$PROJECT_ROOT/src/main/java" -name '*.java' | wc -l)
test_count=$(find "$PROJECT_ROOT/src/test/java" -name '*Test.java' | wc -l)
todo_count=$(grep -R "UnsupportedOperationException" "$PROJECT_ROOT/src/main/java" | wc -l)

(( main_count >= 8 )) || { echo "expected at least 8 main classes" >&2; exit 1; }
(( test_count >= 8 )) || { echo "expected at least 8 test classes" >&2; exit 1; }
(( todo_count >= 8 )) || { echo "expected TODO implementation stubs" >&2; exit 1; }

if grep -RInE '/home/|gho_[A-Za-z0-9]+' "$REPO_ROOT" \
  --exclude=verify_structure.sh \
  --exclude-dir=.git --exclude-dir=.cache --exclude-dir=build; then
  echo "absolute home path or credential-shaped text found" >&2
  exit 1
fi

for script in "$PROJECT_ROOT"/scripts/*.sh; do
  bash -n "$script"
done

echo "Structure verified: $main_count source files, $test_count test files, $todo_count TODO stubs."

#!/usr/bin/env bash
set -euo pipefail
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BUILD_DIR="$PROJECT_DIR/build/classes"
LOCALE="${1:-en-US}"
command -v javac >/dev/null 2>&1 || { echo "JDK 17+ is required" >&2; exit 1; }
command -v java >/dev/null 2>&1 || { echo "Java runtime is required" >&2; exit 1; }
rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR"
find "$PROJECT_DIR/src" -type f -name '*.java' -print0 | xargs -0 javac --release 17 -encoding UTF-8 -d "$BUILD_DIR"
mkdir -p "$BUILD_DIR/labs/pm/data"
cp "$PROJECT_DIR"/src/labs/pm/data/resources*.properties "$BUILD_DIR/labs/pm/data/"
java -Dfile.encoding=UTF-8 -cp "$BUILD_DIR" labs.pm.app.Shop "$LOCALE"

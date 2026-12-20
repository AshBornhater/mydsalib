#!/usr/bin/env bash
set -e

cd "$(dirname "$0")/.."

if ! command -v javac >/dev/null 2>&1 || ! command -v java >/dev/null 2>&1; then
    echo "Error: JDK (javac and java) is not installed or not in PATH."
    exit 1
fi

mkdir -p out/classes
javac -encoding UTF-8 -d out/classes -sourcepath src src/com/dsalib/Main.java
set +e
java -cp out/classes com.dsalib.Main
EXIT_CODE=$?
echo ""
read -r -p "Press Enter to exit..."
exit $EXIT_CODE

#!/usr/bin/env bash
set -e

mkdir -p out/classes out/test-classes
javac -encoding UTF-8 -d out/classes $(find src -name "*.java")
javac -encoding UTF-8 -cp out/classes -d out/test-classes $(find test -name "*.java")
set +e
java -cp out/classes:out/test-classes com.dsalib.AllTests
EXIT_CODE=$?
echo ""
read -r -p "Press Enter to exit..."
exit $EXIT_CODE

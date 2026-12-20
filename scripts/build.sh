#!/usr/bin/env bash
set -e

mkdir -p out/classes
javac -encoding UTF-8 -d out/classes $(find src -name "*.java")
jar cf out/mydsalib.jar -C out/classes .
echo "Build succeeded: out/mydsalib.jar"

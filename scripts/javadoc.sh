#!/usr/bin/env bash
set -e

mkdir -p docs/javadoc
javadoc -encoding UTF-8 -d docs/javadoc -sourcepath src -subpackages dsalib
echo "Javadoc generated in docs/javadoc"

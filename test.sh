#!/bin/bash
# Compile le programme et les tests puis lance JUnit (sans Maven)
set -e

JUNIT_JAR="${JUNIT_JAR:-/usr/share/java/junit-platform-console-standalone.jar}"

if [ ! -f "$JUNIT_JAR" ]; then
    echo "JAR JUnit introuvable : $JUNIT_JAR"
    echo "Installer avec : sudo apt install -y junit5"
    exit 1
fi

rm -rf build/classes build/test-classes build/test-reports
mkdir -p build/classes build/test-classes build/test-reports

echo "== Compilation du programme =="
javac --release 17 -encoding UTF-8 -d build/classes $(find src/main/java -name "*.java")

echo "== Compilation des tests =="
javac --release 17 -encoding UTF-8 -d build/test-classes -cp "build/classes:$JUNIT_JAR" $(find src/test/java -name "*.java")

echo "== Execution des tests JUnit =="
java -jar "$JUNIT_JAR" \
    --class-path build/classes:build/test-classes \
    --scan-class-path \
    --reports-dir build/test-reports \
    --details tree

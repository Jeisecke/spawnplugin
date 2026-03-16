#!/usr/bin/env bash

# Pfade
SRC="src/main/java"
RES="src/main/resources"
OUT="out"
JAR="SpawnP.jar"
LIB="lib/paper.jar"

# Ordner für .class erstellen
mkdir -p "$OUT"

# Kompilieren
javac -cp "$LIB" -d "$OUT" $(find "$SRC" -name "*.java")
if [ $? -ne 0 ]; then
    echo "❌ Kompilieren fehlgeschlagen"
    exit 1
fi

# JAR bauen
jar cf "$JAR" -C "$OUT" . -C "$RES" .
if [ $? -ne 0 ]; then
    echo "❌ JAR-Erstellung fehlgeschlagen"
    exit 1
fi

echo "✅ Fertige JAR: $JAR"


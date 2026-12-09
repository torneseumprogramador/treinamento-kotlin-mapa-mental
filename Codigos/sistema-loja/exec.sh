#!/usr/bin/env bash
# Uso: ./exec.sh        → roda loja.kt
#      ./exec.sh outro.kt
cd "$(dirname "$0")"
ARQUIVO="${1:-loja.kt}"
BASE="$(basename "${ARQUIVO%.kt}")"
kotlinc "$ARQUIVO" -include-runtime -d "$BASE.jar"
java -jar "$BASE.jar"

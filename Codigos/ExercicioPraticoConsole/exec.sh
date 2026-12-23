#!/usr/bin/env bash
# Uso: ./exec.sh
cd "$(dirname "$0")"
kotlinc main.kt tela/*.kt loja/*.kt models/*.kt data/*.kt -include-runtime -d main.jar
java -jar main.jar

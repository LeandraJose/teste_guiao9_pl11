#!/bin/bash
# Compila e executa o programa. A ultima linha mostra o tempo total.
set -e
cd "$(dirname "$0")"
rm -rf out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -Xmx128m -cp out pt.ul.fc.Principal

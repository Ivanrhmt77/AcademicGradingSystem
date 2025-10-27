#!/bin/bash
GREEN='\033[0;32m'
NC='\033[0m'

echo "🚀 Meng-compile project..."
javac -d bin -sourcepath src src/**/*.java
if [ $? -eq 0 ]; then
    echo "✅ Kompilasi berhasil, menjalankan program..."
    java -cp bin App
else
    echo "❌ Kompilasi gagal."
fi

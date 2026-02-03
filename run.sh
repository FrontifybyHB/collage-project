#!/bin/bash

# Compile all Java files
echo "🔨 Compiling Java project..."
mkdir -p bin

# Find and compile all .java files
find src -name "*.java" -print | xargs javac -d bin

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "🚀 Running Resume Shortlisting Engine..."
    echo ""
    
    # Run the main class
    java -cp bin Main
else
    echo "❌ Compilation failed!"
    exit 1
fi

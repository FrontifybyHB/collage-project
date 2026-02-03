#!/bin/bash

echo "🚀 Starting Resume Shortlisting Application"
echo "==========================================="
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "⚠️  Maven is not installed. Installing via Homebrew..."
    brew install maven
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "⚠️  Java is not installed. Please install Java 17+ first."
    echo "   Run: brew install openjdk@17"
    exit 1
fi

echo "✅ Prerequisites check passed"
echo ""

# Start backend in background
echo "📦 Starting Spring Boot backend..."
mvn spring-boot:run &
BACKEND_PID=$!

# Wait for backend to start
echo "⏳ Waiting for backend to start (30 seconds)..."
sleep 30

# Check if backend is running
if curl -s http://localhost:8080/api/health > /dev/null; then
    echo "✅ Backend is running on http://localhost:8080"
else
    echo "❌ Backend failed to start"
    kill $BACKEND_PID 2>/dev/null
    exit 1
fi

# Start frontend
echo ""
echo "🎨 Starting React frontend..."
cd frontend
npm run dev

# Cleanup on exit
trap "kill $BACKEND_PID 2>/dev/null" EXIT

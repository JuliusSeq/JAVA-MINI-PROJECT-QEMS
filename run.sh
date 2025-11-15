#!/bin/bash
# QEMS - Quality Education Management System
# Linux/Mac Run Script

echo "========================================"
echo "QEMS - Starting Application"
echo "========================================"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install JDK 8 or higher"
    exit 1
fi

echo "Java detected successfully!"
java -version
echo ""

# Set classpath
CLASSPATH="lib/*:src"

# Create bin directory if not exists
mkdir -p bin

# Compile Java files
echo "Compiling Java source files..."
javac -d bin -cp "$CLASSPATH" \
    src/main/SplashScreen.java \
    src/main/LoginFrame.java \
    src/main/RegisterFrame.java \
    src/main/AdminDashboard.java \
    src/main/FacultyDashboard.java \
    src/main/StudentDashboard.java \
    src/database/*.java \
    src/models/*.java \
    src/controllers/*.java \
    src/utils/*.java

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Compilation failed!"
    echo "Please check for errors in source code"
    exit 1
fi

echo "Compilation successful!"
echo ""

# Update classpath
CLASSPATH="bin:lib/*:resources"

# Run the application
echo "Starting QEMS Application..."
echo ""
java -cp "$CLASSPATH" main.SplashScreen

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Application failed to start!"
    echo "Please check database configuration and MySQL server"
    exit 1
fi

echo ""
echo "Application closed successfully!"

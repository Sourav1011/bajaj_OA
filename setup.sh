#!/bin/bash

# Bajaj Qualifier API - Setup Script for Linux/Mac
# This script helps you set up Maven and build the project

echo "========================================"
echo "Bajaj Qualifier API - Setup Script"
echo "========================================"
echo

# Check Java
echo "[1/4] Checking Java installation..."
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed!"
    echo "Please download Java 17+ from: https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi
echo "    ✓ Java is installed"
java -version
echo

# Check Maven
echo "[2/4] Checking Maven installation..."
if ! command -v mvn &> /dev/null; then
    echo "WARNING: Maven is not installed!"
    echo
    echo "To install Maven on Mac:"
    echo "  brew install maven"
    echo
    echo "To install Maven on Linux (Ubuntu/Debian):"
    echo "  sudo apt-get install maven"
    echo
    echo "To install Maven manually:"
    echo "  1. Download from https://maven.apache.org/download.cgi"
    echo "  2. Extract and set MAVEN_HOME"
    echo "  3. Add \$MAVEN_HOME/bin to PATH"
    echo
    exit 1
fi
echo "    ✓ Maven is installed"
mvn -version
echo

# Build project
echo "[3/4] Building the project..."
mvn clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "ERROR: Build failed!"
    exit 1
fi
echo "    ✓ Build successful"
echo

# Run tests
echo "[4/4] Running tests..."
mvn test
if [ $? -ne 0 ]; then
    echo "WARNING: Some tests failed!"
else
    echo "    ✓ All tests passed!"
fi
echo

echo "========================================"
echo "Setup Complete!"
echo "========================================"
echo
echo "To run the application locally:"
echo "  mvn spring-boot:run"
echo
echo "Or:"
echo "  java -jar target/bajaj-qualifier-api-1.0.0.jar"
echo
echo "API will be available at:"
echo "  http://localhost:8080/bfhl"
echo
echo "For deployment options, see: DEPLOYMENT.md"
echo "For quick start guide, see: QUICKSTART.md"
echo

@echo off
REM Bajaj Qualifier API - Setup Script for Windows
REM This script helps you set up Maven and build the project

echo ========================================
echo Bajaj Qualifier API - Setup Script
echo ========================================
echo.

REM Check Java
echo [1/4] Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed!
    echo Please download Java 17+ from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)
echo     ✓ Java is installed
java -version
echo.

REM Check Maven
echo [2/4] Checking Maven installation...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo WARNING: Maven is not installed or not in PATH!
    echo.
    echo To install Maven:
    echo Option 1 (Using Chocolatey):
    echo   choco install maven
    echo.
    echo Option 2 (Manual):
    echo   1. Download from https://maven.apache.org/download.cgi
    echo   2. Extract to a folder, e.g., C:\apache-maven-3.9.4
    echo   3. Add the bin folder to your PATH
    echo.
    echo Option 3 (Using WSL):
    echo   wsl sudo apt-get install maven
    echo.
    pause
    exit /b 1
)
echo     ✓ Maven is installed
mvn -version
echo.

REM Build project
echo [3/4] Building the project...
call mvn clean package -DskipTests
if %errorlevel% neq 0 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)
echo     ✓ Build successful
echo.

REM Run tests
echo [4/4] Running tests...
call mvn test
if %errorlevel% neq 0 (
    echo WARNING: Some tests failed!
    echo This might be okay depending on your environment.
) else (
    echo     ✓ All tests passed!
)
echo.

echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo To run the application locally:
echo   mvn spring-boot:run
echo.
echo Or:
echo   java -jar target\bajaj-qualifier-api-1.0.0.jar
echo.
echo API will be available at:
echo   http://localhost:8080/bfhl
echo.
echo For deployment options, see: DEPLOYMENT.md
echo For quick start guide, see: QUICKSTART.md
echo.
pause

@echo off
echo ========================================
echo Webhook SQL System - Quick Start
echo ========================================
echo.

echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17+ and add it to PATH
    echo See SETUP.md for detailed instructions
    pause
    exit /b 1
)

echo Checking Maven installation...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and add it to PATH
    echo See SETUP.md for detailed instructions
    pause
    exit /b 1
)

echo.
echo Java and Maven are available!
echo.

echo Building the project...
call mvn clean compile
if %errorlevel% neq 0 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo Build successful! Creating JAR file...
call mvn clean package
if %errorlevel% neq 0 (
    echo ERROR: Package creation failed!
    pause
    exit /b 1
)

echo.
echo Package created successfully!
echo.

echo Starting the application...
echo The application will be available at: http://localhost:8080
echo H2 Console will be available at: http://localhost:8080/h2-console
echo.
echo Press Ctrl+C to stop the application
echo.

call mvn spring-boot:run

pause 
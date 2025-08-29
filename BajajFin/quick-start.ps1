# Webhook SQL System - Quick Start PowerShell Script

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Webhook SQL System - Quick Start" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check Java installation
Write-Host "Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    if ($javaVersion) {
        Write-Host "✓ Java is available: $javaVersion" -ForegroundColor Green
    } else {
        throw "Java version not found"
    }
} catch {
    Write-Host "✗ ERROR: Java is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Java 17+ and add it to PATH" -ForegroundColor Red
    Write-Host "See SETUP.md for detailed instructions" -ForegroundColor Red
    Read-Host "Press Enter to continue"
    exit 1
}

# Check Maven installation
Write-Host "Checking Maven installation..." -ForegroundColor Yellow
try {
    $mvnVersion = mvn -version 2>&1 | Select-String "Apache Maven"
    if ($mvnVersion) {
        Write-Host "✓ Maven is available: $mvnVersion" -ForegroundColor Green
    } else {
        throw "Maven version not found"
    }
} catch {
    Write-Host "✗ ERROR: Maven is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Maven and add it to PATH" -ForegroundColor Red
    Write-Host "See SETUP.md for detailed instructions" -ForegroundColor Red
    Read-Host "Press Enter to continue"
    exit 1
}

Write-Host ""
Write-Host "Java and Maven are available!" -ForegroundColor Green
Write-Host ""

# Build the project
Write-Host "Building the project..." -ForegroundColor Yellow
try {
    mvn clean compile
    if ($LASTEXITCODE -ne 0) {
        throw "Build failed with exit code $LASTEXITCODE"
    }
    Write-Host "✓ Build successful!" -ForegroundColor Green
} catch {
    Write-Host "✗ ERROR: Build failed!" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
    Read-Host "Press Enter to continue"
    exit 1
}

Write-Host ""
Write-Host "Build successful! Creating JAR file..." -ForegroundColor Yellow

# Create package
try {
    mvn clean package
    if ($LASTEXITCODE -ne 0) {
        throw "Package creation failed with exit code $LASTEXITCODE"
    }
    Write-Host "✓ Package created successfully!" -ForegroundColor Green
} catch {
    Write-Host "✗ ERROR: Package creation failed!" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
    Read-Host "Press Enter to continue"
    exit 1
}

Write-Host ""
Write-Host "Package created successfully!" -ForegroundColor Green
Write-Host ""

# Start the application
Write-Host "Starting the application..." -ForegroundColor Yellow
Write-Host "The application will be available at: http://localhost:8080" -ForegroundColor Cyan
Write-Host "H2 Console will be available at: http://localhost:8080/h2-console" -ForegroundColor Cyan
Write-Host ""
Write-Host "Press Ctrl+C to stop the application" -ForegroundColor Yellow
Write-Host ""

try {
    mvn spring-boot:run
} catch {
    Write-Host "Application stopped or encountered an error" -ForegroundColor Yellow
}

Read-Host "Press Enter to continue" 
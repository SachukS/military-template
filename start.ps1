# ============================================
# Military Personnel API - Start Script
# ============================================

Write-Host "========================================" -ForegroundColor Cyan
Write-Host " Military Personnel API - Quick Start" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# --- JAVA_HOME Setup ---
$javaHome = "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"

if (Test-Path $javaHome) {
    $env:JAVA_HOME = $javaHome
    $env:Path = "$javaHome\bin;$env:Path"
    Write-Host "[OK] Java found: $javaHome" -ForegroundColor Green
} else {
    Write-Host "[ERROR] Java not found at: $javaHome" -ForegroundColor Red
    Write-Host "Install JDK 17 or update path in script" -ForegroundColor Yellow
    exit 1
}

# --- Docker Check ---
Write-Host ""
Write-Host "Checking Docker..." -ForegroundColor Yellow

$dockerInfo = docker info 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "[WARNING] Docker is not running. Starting Docker Desktop..." -ForegroundColor Yellow
    Start-Process "C:\Program Files\Docker\Docker\Docker Desktop.exe"
    Write-Host "Waiting for Docker to start (30 seconds)..." -ForegroundColor Yellow
    Start-Sleep -Seconds 30
} else {
    Write-Host "[OK] Docker is running" -ForegroundColor Green
}

# --- Database Container Check ---
Write-Host ""
Write-Host "Checking PostgreSQL database..." -ForegroundColor Yellow

$dbContainer = docker ps --filter "name=military-db" --format "{{.Names}}" 2>&1

if ($dbContainer -match "military-db") {
    Write-Host "[OK] PostgreSQL container is running" -ForegroundColor Green
} else {
    Write-Host "Starting PostgreSQL via docker-compose..." -ForegroundColor Yellow
    docker-compose up -d
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "[OK] PostgreSQL started successfully" -ForegroundColor Green
        Write-Host "Waiting for DB to be ready (5 seconds)..." -ForegroundColor Yellow
        Start-Sleep -Seconds 5
    } else {
        Write-Host "[ERROR] Failed to start PostgreSQL" -ForegroundColor Red
        exit 1
    }
}

# --- Start Spring Boot ---
Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host " Starting Spring Boot application..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "API:        http://localhost:8080" -ForegroundColor Green
Write-Host "Swagger UI: http://localhost:8080/swagger-ui.html" -ForegroundColor Green
Write-Host ""
Write-Host "Press Ctrl+C to stop" -ForegroundColor Yellow
Write-Host ""

.\mvnw.cmd spring-boot:run

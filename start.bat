@echo off
chcp 65001 >nul
echo ========================================
echo  Military Personnel API - Quick Start
echo ========================================
echo.

REM --- Налаштування JAVA_HOME ---
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"

if exist "%JAVA_HOME%\bin\java.exe" (
    echo [OK] Java знайдено: %JAVA_HOME%
    set "PATH=%JAVA_HOME%\bin;%PATH%"
) else (
    echo [ERROR] Java не знайдено за шляхом: %JAVA_HOME%
    echo Встановіть JDK 17 або змініть шлях у скрипті
    pause
    exit /b 1
)

REM --- Перевірка Docker ---
echo.
echo Перевірка Docker...
docker info >nul 2>&1
if errorlevel 1 (
    echo [WARNING] Docker не запущений. Запустіть Docker Desktop вручну.
    pause
    exit /b 1
)
echo [OK] Docker працює

REM --- Перевірка контейнера БД ---
echo.
echo Перевірка бази даних PostgreSQL...
docker ps --filter "name=military-db" --format "{{.Names}}" | findstr /C:"military-db" >nul
if errorlevel 1 (
    echo Запуск PostgreSQL через docker-compose...
    docker-compose up -d
    if errorlevel 1 (
        echo [ERROR] Помилка запуску PostgreSQL
        pause
        exit /b 1
    )
    echo [OK] PostgreSQL запущено успішно
    echo Очікую готовність БД (5 секунд)...
    timeout /t 5 /nobreak >nul
) else (
    echo [OK] PostgreSQL контейнер вже запущений
)

REM --- Запуск Spring Boot ---
echo.
echo ========================================
echo  Запуск Spring Boot додатку...
echo ========================================
echo.
echo API:        http://localhost:8080
echo Swagger UI: http://localhost:8080/swagger-ui.html
echo.
echo Для зупинки натисніть Ctrl+C
echo.

call mvnw.cmd spring-boot:run

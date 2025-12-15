@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

color 0A
cls
echo ========================================
echo  Military Personnel API - Quick Start
echo ========================================
echo.

REM --- Налаштування JAVA_HOME ---
echo [*] Перевірка Java...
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

REM --- Перевірка та запуск Docker ---
echo.
echo [*] Перевірка Docker...
docker info >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Docker не запущений!
    echo Запускаю Docker Desktop...
    start "" "C:\Program Files\Docker\Docker\Docker Desktop.exe"
    echo [*] Чекаю 10 секунд для ініціалізації Docker...
    timeout /t 10 /nobreak
    docker info >nul 2>&1
    if errorlevel 1 (
        echo [ERROR] Docker все ще недоступний
        pause
        exit /b 1
    )
)
echo [OK] Docker запущено

REM --- Перевірка та запуск PostgreSQL ---
echo.
echo [*] Перевірка PostgreSQL контейнера...
docker ps -a --format "table" 2>nul | findstr /I "military-db" >nul 2>&1
if errorlevel 1 (
    echo [*] Контейнер не знайдено. Запускаю docker-compose...
    call docker-compose up -d
    if errorlevel 1 (
        echo [ERROR] Помилка запуску PostgreSQL
        pause
        exit /b 1
    )
    echo [OK] PostgreSQL запущено
    echo [*] Чекаю 8 секунд для ініціалізації БД...
    timeout /t 8 /nobreak
) else (
    docker ps --format "table" 2>nul | findstr /I "military-db" >nul 2>&1
    if errorlevel 1 (
        echo [*] Контейнер зупинений. Запускаю його...
        call docker-compose up -d
        echo [*] Чекаю 5 секунд для запуску БД...
        timeout /t 5 /nobreak
    ) else (
        echo [OK] PostgreSQL контейнер вже запущений
    )
)

REM --- Очистка та компіляція проекту ---
echo.
echo [*] Очистка та компіляція проекту...
call mvnw.cmd clean compile -q
if errorlevel 1 (
    echo [WARNING] Помилка при компіляції, але продовжуємо...
)

REM --- Запуск Spring Boot ---
echo.
cls
echo ========================================
echo  Military Personnel API запущено!
echo ========================================
echo.
echo API:              http://localhost:8080
echo Swagger UI:       http://localhost:8080/swagger-ui.html
echo Actuator Health:  http://localhost:8080/actuator/health
echo.
echo Статус бази даних: Перевіряється...
echo.
echo =====================================================
echo Для зупинки натисніть Ctrl+C
echo =====================================================
echo.

REM --- Основний цикл запуску з автоматичним перезапуском ---
:START_APP
echo.
echo [*] Запускаю Spring Boot...
echo [*] Час запуску: %date% %time%
echo.

call mvnw.cmd spring-boot:run

REM --- Якщо програма завершена або упала ---
echo.
echo =====================================================
echo [!] Програма завершена!
echo =====================================================
echo.
echo Опції:
echo 1 - Перезапустити програму
echo 2 - Перезапустити Docker контейнери та програму
echo 3 - Завершити роботу
echo.

set /p choice="Виберіть дію (1-3): "

if "%choice%"=="1" (
    cls
    echo [*] Перезапуск програми...
    timeout /t 2 /nobreak
    goto START_APP
)

if "%choice%"=="2" (
    echo [*] Перезапуск Docker контейнерів...
    call docker-compose down
    timeout /t 3 /nobreak
    call docker-compose up -d
    echo [*] Чекаю 5 секунд...
    timeout /t 5 /nobreak
    cls
    echo [*] Перезапуск програми...
    timeout /t 2 /nobreak
    goto START_APP
)

if "%choice%"=="3" (
    echo [*] Завершення роботи...
    exit /b 0
)

cls
echo [ERROR] Невідомий вибір. Спробуйте ще раз.
timeout /t 2 /nobreak
goto START_APP

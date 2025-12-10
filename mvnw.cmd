@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM CHECKSTYLE:OFF

@echo off
setlocal enabledelayedexpansion

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%../..

@REM Resolve any "." and ".." in APP_HOME to make it shorter.
for %%i in ("%APP_HOME%") do set APP_HOME=%%~fi

@REM Add default JVM options here. You can also use JAVA_OPTS and MAVEN_OPTS to pass JVM options to this wrapper.
set DEFAULT_JVM_OPTS="-Dorg.slf4j.simpleLogger.defaultLogLevel=info" "-Dorg.slf4j.simpleLogger.logFile=System.err"

@REM Find java.exe
if defined JAVA_HOME goto findJavaFromJavaHome

set JAVA_EXE=java.exe
%JAVA_EXE% -version >NUL 2>&1
if "%ERRORLEVEL%" == "0" goto init

echo.
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto fail

:findJavaFromJavaHome
set JAVA_HOME=%JAVA_HOME:"=%
set JAVA_EXE=%JAVA_HOME%/bin/java.exe

if exist "%JAVA_EXE%" goto init

echo.
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
echo.
echo Please set the JAVA_HOME variable in your environment to match the
echo location of your Java installation.

goto fail

:init
@REM Find the project basedir, i.e. the directory that contains the top level directory ".mvn".
set MAVEN_PROJECTBASEDIR=%APP_HOME%
cd /d "%MAVEN_PROJECTBASEDIR%"
if not "%MAVEN_PROJECTBASEDIR%"=="" (
  set MAVEN_PROJECTBASEDIR=%cd%
)

set WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

set DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
for /F "tokens=1,2 delims==" %%A in ("%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties") do (
    if "%%A"=="wrapperUrl" (
        set DOWNLOAD_URL=%%B
    )
    if "%%A"=="distributionUrl" (
        set DISTRIBUTION_URL=%%B
    )
)

if not "%MAVEN_SKIP_RC%"=="" goto skipRcPre
@REM check for pre script, once with legacy .bat ending and once with .cmd ending
if exist "%MAVEN_PROJECTBASEDIR%\mavenrc_pre.bat" (
    %CMD% "%MAVEN_PROJECTBASEDIR%\mavenrc_pre.bat" %*
)
if exist "%MAVEN_PROJECTBASEDIR%\mavenrc_pre.cmd" (
    %CMD% "%MAVEN_PROJECTBASEDIR%\mavenrc_pre.cmd" %*
)
:skipRcPre

@setlocal

set MAVEN_CMD_LINE_ARGS=%*

@REM Reaching here means variables are defined and arguments have been captured
:endInit

@REM if exist "%MAVEN_PROJECTBASEDIR%.mvn\jvm.config" (
@REM   for /f "delims=" %%a in ('type "%MAVEN_PROJECTBASEDIR%.mvn\jvm.config"') do set JVM_CONFIG_MAVEN_PROPS=!JVM_CONFIG_MAVEN_PROPS! %%a
@REM )

set JVM_CONFIG_MAVEN_PROPS=%JVM_CONFIG_MAVEN_PROPS% %MAVEN_OPTS% %JAVA_OPTS%

@REM Download maven-wrapper.jar if not present
if not exist "%WRAPPER_JAR%" (
    if not "%MVNW_REPOURL%"=="" (
        set DOWNLOAD_URL="%MVNW_REPOURL%/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
    )
    powershell -Command "&{ $ErrorActionPreference='Stop' ; [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object Net.WebClient).DownloadFile('%DOWNLOAD_URL%', '%WRAPPER_JAR%') }" || goto error
)

@REM Download maven distribution zip file if it has not been downloaded already.
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    if not "%MVNW_REPOURL%"=="" (
        set DISTRIBUTION_URL="%MVNW_REPOURL%/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"
    )
    powershell -Command "&{ $ErrorActionPreference='Stop' ; [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object Net.WebClient).DownloadFile('%DISTRIBUTION_URL%', '%MAVEN_HOME%') }" || goto error
    cd /d "%MAVEN_PROJECTBASEDIR%"
)

@REM-- MavenWrapperMain.class
if exist "%WRAPPER_JAR%" (
    set SLF4J_BASE_URL=https://repo.maven.apache.org/maven2/org/slf4j
    set SLF4J_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\slf4j-api-1.7.36.jar
    set SLF4J_SIMPLE_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\slf4j-simple-1.7.36.jar

    if not exist "!SLF4J_JAR!" (
        powershell -Command "&{ $ErrorActionPreference='Stop' ; [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object Net.WebClient).DownloadFile('!SLF4J_BASE_URL!/slf4j-api/1.7.36/slf4j-api-1.7.36.jar', '!SLF4J_JAR!') }"
    )
    if not exist "!SLF4J_SIMPLE_JAR!" (
        powershell -Command "&{ $ErrorActionPreference='Stop' ; [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object Net.WebClient).DownloadFile('!SLF4J_BASE_URL!/slf4j-simple/1.7.36/slf4j-simple-1.7.36.jar', '!SLF4J_SIMPLE_JAR!') }"
    )

    set CLASSWORLDS_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\classworlds-1.2.3.jar
    if not exist "!CLASSWORLDS_JAR!" (
        powershell -Command "&{ $ErrorActionPreference='Stop' ; [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object Net.WebClient).DownloadFile('https://repo.maven.apache.org/maven2/classworlds/classworlds/1.2.3/classworlds-1.2.3.jar', '!CLASSWORLDS_JAR!') }"
    )

    "%JAVA_EXE%" %DEFAULT_JVM_OPTS% %JVM_CONFIG_MAVEN_PROPS% -classpath "%WRAPPER_JAR%;%SLF4J_JAR%;%SLF4J_SIMPLE_JAR%;%CLASSWORLDS_JAR%" -Dbasedir="%MAVEN_PROJECTBASEDIR%" -Dfile.encoding=UTF-8 -Duser.country=US -Duser.language=en -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" "org.apache.maven.wrapper.MavenWrapperMain" %MAVEN_CMD_LINE_ARGS%
    if ERRORLEVEL 1 goto error
    goto end
)
else
    echo Error: JAVA_HOME not found in your environment. Please set the JAVA_HOME variable in your environment to match the location of your Java installation.
    goto fail

:error
setlocal
set ERROR_CODE=1

:end
@endlocal

exit /b %ERROR_CODE%

:fail
exit /b 1

@REM CHECKSTYLE:ON

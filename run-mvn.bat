@echo off
REM Configure JAVA_HOME and PATH for this session then run Maven
set "JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot"
set "MAVEN_BIN=C:\Users\gera13\scoop\apps\maven\current\bin"
set "PATH=%MAVEN_BIN%;%JAVA_HOME%\bin;%PATH%"
echo JAVA_HOME=%JAVA_HOME%
mvn -DskipTests clean compile -e
pause

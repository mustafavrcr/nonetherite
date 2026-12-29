@echo off
setlocal
cd /d "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
  echo Java was not found. Install Java 21 JDK and add it to PATH.
  pause
  exit /b 1
)
where mvn >nul 2>nul
if errorlevel 1 (
  echo Maven was not found. Install Apache Maven and add its bin folder to PATH.
  pause
  exit /b 1
)
echo Building NoNetheriteTemplate for Paper 1.21.11...
call mvn clean package
if errorlevel 1 goto failed
echo.
echo BUILD SUCCESSFUL!
echo Your plugin JAR is in: target\NoNetheriteTemplate.jar
pause
exit /b 0
:failed
echo.
echo BUILD FAILED. Read the Maven error above.
pause
exit /b 1

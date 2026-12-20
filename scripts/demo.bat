@echo off
setlocal
cd /d "%~dp0\.."

where javac >nul 2>nul
if errorlevel 1 (
    echo Error: JDK ^(javac^) is not installed or not in PATH.
    exit /b 1
)

where java >nul 2>nul
if errorlevel 1 (
    echo Error: JDK ^(java^) is not installed or not in PATH.
    exit /b 1
)

if not exist out\classes mkdir out\classes
javac -encoding UTF-8 -d out\classes -sourcepath src src\com\dsalib\Main.java
if errorlevel 1 exit /b 1

java -cp out\classes com.dsalib.Main
set EXIT_CODE=%errorlevel%
echo.
pause
exit /b %EXIT_CODE%

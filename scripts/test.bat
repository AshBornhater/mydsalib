@echo off
setlocal enabledelayedexpansion
cd /d "%~dp0\.."

if not exist out\classes mkdir out\classes
if not exist out\test-classes mkdir out\test-classes

set SRC_FILES=
for /r src %%f in (*.java) do (
    set SRC_FILES=!SRC_FILES! "%%f"
)
javac -encoding UTF-8 -d out\classes !SRC_FILES!
if errorlevel 1 exit /b 1

set TEST_FILES=
for /r test %%f in (*.java) do (
    set TEST_FILES=!TEST_FILES! "%%f"
)
javac -encoding UTF-8 -cp out\classes -d out\test-classes !TEST_FILES!
if errorlevel 1 exit /b 1

java -cp out\classes;out\test-classes com.dsalib.AllTests
set EXIT_CODE=%errorlevel%
echo.
pause
exit /b %EXIT_CODE%

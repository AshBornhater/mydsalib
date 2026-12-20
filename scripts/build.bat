@echo off
setlocal enabledelayedexpansion
cd /d "%~dp0\.."

if not exist out\classes mkdir out\classes
set SOURCES=
for /r src %%f in (*.java) do (
    set SOURCES=!SOURCES! "%%f"
)

javac -encoding UTF-8 -d out\classes !SOURCES!
if errorlevel 1 exit /b 1

jar cf out\mydsalib.jar -C out\classes .
if errorlevel 1 exit /b 1

echo Build succeeded: out\mydsalib.jar

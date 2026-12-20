@echo off
setlocal
cd /d "%~dp0\.."

if not exist docs\javadoc mkdir docs\javadoc
javadoc -encoding UTF-8 -d docs\javadoc -sourcepath src -subpackages com.dsalib
if errorlevel 1 exit /b 1

echo Javadoc generated in docs\javadoc

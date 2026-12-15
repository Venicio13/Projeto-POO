@echo off
if not exist "%~dp0Valebruma.jar" call "%~dp0Compilar.bat"
if not exist "%~dp0Valebruma.jar" exit /b 1
start "" javaw -jar "%~dp0Valebruma.jar"

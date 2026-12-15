@echo off
setlocal
cd /d "%~dp0.."
set "saida=%TEMP%\Valebruma-%RANDOM%-%RANDOM%"
mkdir "%saida%" || exit /b 1
javac -encoding UTF-8 -classpath "%saida%" -sourcepath . -d "%saida%" interface-grafica\Valebruma.java || goto erro
jar --create --file interface-grafica\Valebruma.jar --main-class Valebruma -C "%saida%" . -C interface-grafica imagens || goto erro
echo Valebruma.jar atualizado.
exit /b 0
:erro
echo Confira se o JDK 21 esta instalado.
pause
exit /b 1

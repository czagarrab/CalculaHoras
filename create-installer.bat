@echo off
REM Script para crear instalador nativo de Windows

echo ========================================
echo   CalculaHoras - Creando instalador...
echo ========================================
echo.

echo Paso 1: Compilando proyecto...
call mvn clean package

echo.
echo Paso 2: Creando imagen de runtime...
call mvn javafx:jlink

echo.
echo Paso 3: Creando instalador nativo...
call mvn jpackage:jpackage

echo.
echo ========================================
echo   Instalador creado en: target\dist\
echo ========================================
echo.

pause

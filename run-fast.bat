@echo off
REM Script para ejecutar CalculaHoras sin recompilar

echo ========================================
echo   CalculaHoras - Modo Rapido
echo ========================================
echo.
echo Ejecutando sin recompilar...
echo.

mvn javafx:run

if errorlevel 1 (
    echo.
    echo Error: La aplicacion no se pudo ejecutar
    echo Intenta compilar primero con: build.bat
)

pause

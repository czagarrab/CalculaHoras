@echo off
REM Script para ejecutar CalculaHoras con Maven

echo ========================================
echo   CalculaHoras - Ejecutando...
echo ========================================
echo.
echo Asegurate de tener Maven instalado y configurado.
echo Este script usa Maven para ejecutar con JavaFX correctamente.
echo.

mvn javafx:run

if errorlevel 1 (
    echo.
    echo ========================================
    echo   Error al ejecutar la aplicacion
    echo   Verifica que Maven este instalado
    echo ========================================
)

pause

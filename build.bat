@echo off
REM Script para compilar y empaquetar CalculaHoras

echo ========================================
echo   CalculaHoras - Compilando proyecto...
echo ========================================
echo.

mvn clean package

echo.
echo ========================================
echo   Compilacion completada!
echo   JAR generado en: target\calculahoras-2.0.jar
echo ========================================
echo.

pause

@echo off
REM Script para ejecutar los tests de la aplicación Spring Boot

echo.
echo ========================================
echo Ejecutando Tests de Integración
echo ========================================
echo.

mvn clean test

echo.
echo ========================================
echo Tests completados
echo ========================================
echo.

pause

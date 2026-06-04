@echo off
REM Script para ejecutar la aplicación Spring Boot

echo.
echo ========================================
echo Iniciando Aplicación Spring Boot
echo ========================================
echo.
echo La aplicación estará disponible en: http://localhost:8080
echo Para acceder a la consola H2: http://localhost:8080/h2-console
echo.
echo Presiona Ctrl+C para detener la aplicación
echo.

mvn spring-boot:run

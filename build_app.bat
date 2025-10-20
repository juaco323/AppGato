@echo off
echo.
echo ====================================
echo    Compilador AppGato
echo ====================================
echo.
echo IMPORTANTE: Este script requiere que tengas
echo Android Studio instalado con el SDK de Android.
echo.
echo Si tienes problemas, mejor usa Android Studio:
echo   1. Abre el proyecto en Android Studio
echo   2. Build ^> Clean Project
echo   3. Build ^> Make Project (Ctrl + F9)
echo   4. Run ^> Run 'app' (Shift + F10)
echo.
pause

REM Ejecutar script PowerShell
powershell -ExecutionPolicy Bypass -File "%~dp0build_app.ps1"

pause

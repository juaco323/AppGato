@echo off
REM Script para generar íconos de Android automáticamente
REM Para Windows

echo ============================================================
echo        GENERADOR DE ICONOS - AppGato (Windows)
echo ============================================================
echo.

REM Verificar si Python está instalado
python --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Python no esta instalado
    echo.
    echo Por favor, instala Python desde: https://www.python.org/downloads/
    echo Asegurate de marcar "Add Python to PATH" durante la instalacion
    pause
    exit /b 1
)

echo Python encontrado!
echo.

REM Verificar si Pillow está instalado
python -c "import PIL" >nul 2>&1
if errorlevel 1 (
    echo Pillow no esta instalado. Instalando...
    echo.
    pip install Pillow
    echo.
    if errorlevel 1 (
        echo ERROR: No se pudo instalar Pillow
        pause
        exit /b 1
    )
) else (
    echo Pillow ya esta instalado.
    echo.
)

REM Buscar imagen del logo
if exist "logo_gato.png" (
    set LOGO_FILE=logo_gato.png
) else if exist "logo.png" (
    set LOGO_FILE=logo.png
) else if exist "cat_logo.png" (
    set LOGO_FILE=cat_logo.png
) else if exist "icon.png" (
    set LOGO_FILE=icon.png
) else (
    echo ERROR: No se encuentra la imagen del logo
    echo.
    echo Por favor, coloca tu imagen del gato con uno de estos nombres:
    echo   - logo_gato.png
    echo   - logo.png
    echo   - cat_logo.png
    echo   - icon.png
    echo.
    echo O ejecuta: generate_icons.bat ruta\a\tu\imagen.png
    pause
    exit /b 1
)

echo Usando imagen: %LOGO_FILE%
echo.

REM Ejecutar el script de Python
python generate_icons.py %LOGO_FILE%

echo.
echo ============================================================
echo                      COMPLETADO
echo ============================================================
pause

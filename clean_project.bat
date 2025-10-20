@echo off
REM Script para limpiar archivos innecesarios del proyecto Android
REM Para Windows

echo ============================================================
echo        LIMPIEZA DE ARCHIVOS INNECESARIOS - AppGato
echo ============================================================
echo.

echo Limpiando archivos temporales y de build...
echo.

REM Eliminar carpetas de build
if exist "build" (
    echo Eliminando carpeta build/
    rmdir /s /q "build"
)

if exist "app\build" (
    echo Eliminando carpeta app\build/
    rmdir /s /q "app\build"
)

REM Eliminar archivos de IntelliJ/Android Studio
if exist ".idea" (
    echo Eliminando carpeta .idea/
    rmdir /s /q ".idea"
)

if exist "*.iml" (
    echo Eliminando archivos .iml
    del /q "*.iml"
)

if exist "app\*.iml" (
    del /q "app\*.iml"
)

REM Eliminar caché de Gradle
if exist ".gradle" (
    echo Eliminando carpeta .gradle/
    rmdir /s /q ".gradle"
)

REM Eliminar archivos locales
if exist "local.properties" (
    echo Eliminando local.properties
    del /q "local.properties"
)

REM Eliminar capturas y logs
if exist "captures" (
    echo Eliminando carpeta captures/
    rmdir /s /q "captures"
)

REM Eliminar archivos de respaldo
if exist "*~" (
    echo Eliminando archivos de respaldo
    del /q "*~"
)

REM Eliminar archivos .DS_Store (Mac)
if exist ".DS_Store" (
    del /q ".DS_Store"
)

echo.
echo ============================================================
echo                  LIMPIEZA COMPLETADA
echo ============================================================
echo.
echo Los siguientes archivos fueron eliminados:
echo   - Carpetas build/
echo   - Archivos .iml
echo   - Cache de Gradle (.gradle/)
echo   - Configuracion local (local.properties)
echo   - Archivos temporales
echo.
echo El proyecto esta ahora limpio y listo para abrir en Android Studio.
echo.
pause

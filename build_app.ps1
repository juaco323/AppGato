# =====================================================
# Script de Compilación AppGato
# =====================================================

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "    Compilando AppGato..." -ForegroundColor Yellow
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Establecer ubicación
$projectPath = "C:\Users\jqnfu\Desktop\Proyectos\AppGato"
Set-Location $projectPath

# Buscar Java en Android Studio
$androidSdk = "$env:LOCALAPPDATA\Android\Sdk"
$javaHome = "$androidSdk\jbr"

if (Test-Path $javaHome) {
    Write-Host "✅ Java encontrado en: $javaHome" -ForegroundColor Green
    $env:JAVA_HOME = $javaHome
    $env:PATH = "$javaHome\bin;$env:PATH"
} else {
    Write-Host "❌ ERROR: No se encontró Java en Android Studio SDK" -ForegroundColor Red
    Write-Host ""
    Write-Host "SOLUCIÓN:" -ForegroundColor Yellow
    Write-Host "1. Abre el proyecto en Android Studio" -ForegroundColor White
    Write-Host "2. File > Sync Project with Gradle Files" -ForegroundColor White
    Write-Host "3. Build > Clean Project" -ForegroundColor White
    Write-Host "4. Build > Make Project (Ctrl + F9)" -ForegroundColor White
    Write-Host "5. Run > Run 'app' (Shift + F10)" -ForegroundColor White
    Write-Host ""
    Read-Host "Presiona Enter para salir"
    exit 1
}

Write-Host ""
Write-Host "🧹 Limpiando proyecto..." -ForegroundColor Yellow
& .\gradlew.bat clean

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "❌ Error al limpiar el proyecto" -ForegroundColor Red
    Write-Host "Usa Android Studio en su lugar." -ForegroundColor Yellow
    Read-Host "Presiona Enter para salir"
    exit 1
}

Write-Host ""
Write-Host "🔨 Compilando APK..." -ForegroundColor Yellow
& .\gradlew.bat assembleDebug

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "============================================" -ForegroundColor Green
    Write-Host "    ✅ COMPILACIÓN EXITOSA!" -ForegroundColor Green
    Write-Host "============================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "📱 APK generado en:" -ForegroundColor Cyan
    Write-Host "   app\build\outputs\apk\debug\app-debug.apk" -ForegroundColor White
    Write-Host ""
    Write-Host "📋 Próximos pasos:" -ForegroundColor Yellow
    Write-Host "   1. Conecta tu teléfono Android por USB" -ForegroundColor White
    Write-Host "   2. Habilita 'Depuración USB' en Opciones de desarrollador" -ForegroundColor White
    Write-Host "   3. Copia el APK a tu teléfono" -ForegroundColor White
    Write-Host "   4. Instálalo y ábrelo" -ForegroundColor White
    Write-Host ""
} else {
    Write-Host ""
    Write-Host "❌ Error en la compilación" -ForegroundColor Red
    Write-Host ""
    Write-Host "SOLUCIÓN: Usa Android Studio" -ForegroundColor Yellow
    Write-Host "1. Abre Android Studio" -ForegroundColor White
    Write-Host "2. File > Open > Selecciona: $projectPath" -ForegroundColor White
    Write-Host "3. Build > Clean Project" -ForegroundColor White
    Write-Host "4. Build > Make Project (Ctrl + F9)" -ForegroundColor White
    Write-Host ""
}

Write-Host ""
Read-Host "Presiona Enter para salir"

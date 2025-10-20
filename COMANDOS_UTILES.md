# Comandos Útiles para AppGato

## 🔧 Comandos de Gradle

### Compilar el proyecto
```powershell
# Debug APK
.\gradlew assembleDebug

# Release APK
.\gradlew assembleRelease

# Limpiar build
.\gradlew clean

# Ver todas las tareas disponibles
.\gradlew tasks
```

## 📱 Comandos ADB (Android Debug Bridge)

### Instalar APK
```powershell
# Instalar debug APK
adb install app\build\outputs\apk\debug\app-debug.apk

# Desinstalar app
adb uninstall com.appgato

# Reinstalar (desinstala e instala)
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

### Ver logs de la aplicación
```powershell
# Ver todos los logs
adb logcat

# Ver solo logs de AppGato
adb logcat | findstr "appgato"

# Limpiar logs
adb logcat -c
```

### Verificar dispositivos conectados
```powershell
adb devices
```

### Ver información del dispositivo
```powershell
# Versión de Android
adb shell getprop ro.build.version.release

# Información del dispositivo
adb shell getprop ro.product.model
```

## 🐛 Debugging

### Ver la base de datos Room
```powershell
# Entrar al shell del dispositivo
adb shell

# Ir a la carpeta de la app
cd /data/data/com.appgato/databases

# Ver bases de datos
ls -la

# Salir
exit
```

### Ver SharedPreferences
```powershell
adb shell
cd /data/data/com.appgato/shared_prefs
cat appgato_prefs.xml
exit
```

### Ver memoria usada por la app
```powershell
adb shell dumpsys meminfo com.appgato
```

## 🔔 Testing de Notificaciones

### Programar notificación de prueba manualmente
```powershell
# Enviar broadcast de prueba (si la app lo soporta)
adb shell am broadcast -a android.intent.action.BOOT_COMPLETED
```

### Ver notificaciones activas
```powershell
adb shell dumpsys notification
```

## 📦 Gestión del Proyecto

### Actualizar dependencias
1. Abre Android Studio
2. Ve a File > Project Structure
3. Ve a la pestaña Dependencies
4. Busca actualizaciones disponibles

### Verificar problemas de lint
```powershell
.\gradlew lint
```

### Ver reporte de lint
```powershell
# El reporte estará en:
# app\build\reports\lint-results.html
```

## 🔍 Inspección del APK

### Ver contenido del APK
```powershell
# Requiere tener 7-Zip o WinRAR instalado
# El APK es básicamente un archivo ZIP
# Puedes abrirlo con cualquier descompresor
```

### Analizar APK en Android Studio
1. Build > Analyze APK
2. Selecciona el APK generado
3. Ve el tamaño de recursos, clases, etc.

## 🧪 Testing

### Ejecutar tests unitarios
```powershell
.\gradlew test
```

### Ver reporte de tests
```powershell
# El reporte estará en:
# app\build\reports\tests\testDebugUnitTest\index.html
```

## 📊 Build Variants

### Cambiar variant en Android Studio
1. View > Tool Windows > Build Variants
2. Selecciona debug o release

### Ver información de build
```powershell
.\gradlew properties
```

## 🔄 Git (para GitHub)

### Inicializar repositorio
```powershell
git init
```

### Ver estado
```powershell
git status
```

### Agregar archivos
```powershell
# Agregar todos
git add .

# Agregar específicos
git add app/src/main/java/com/appgato/MainActivity.kt
```

### Commit
```powershell
git commit -m "Tu mensaje aquí"
```

### Ver historial
```powershell
git log --oneline
```

### Crear rama
```powershell
git branch nueva-funcionalidad
git checkout nueva-funcionalidad
```

### Subir a GitHub
```powershell
# Primera vez
git remote add origin https://github.com/TU_USUARIO/AppGato.git
git push -u origin main

# Siguientes veces
git push
```

## 🛠️ Troubleshooting

### Limpiar caché de Gradle
```powershell
.\gradlew clean
.\gradlew --stop
```

### Borrar carpetas build manualmente
```powershell
Remove-Item -Recurse -Force .\app\build
Remove-Item -Recurse -Force .\build
```

### Invalidar caché de Android Studio
En Android Studio:
- File > Invalidate Caches / Restart
- Selecciona "Invalidate and Restart"

### Actualizar wrapper de Gradle
```powershell
.\gradlew wrapper --gradle-version 8.0
```

## 📱 Emulador

### Iniciar emulador desde terminal
```powershell
# Listar emuladores disponibles
emulator -list-avds

# Iniciar emulador específico
emulator -avd Pixel_5_API_33
```

### Borrar datos del emulador
```powershell
emulator -avd Pixel_5_API_33 -wipe-data
```

## 📊 Performance

### Ver uso de CPU
```powershell
adb shell top | findstr "appgato"
```

### Ver uso de batería
```powershell
adb shell dumpsys batterystats com.appgato
```

### Captura de pantalla
```powershell
adb shell screencap -p /sdcard/screenshot.png
adb pull /sdcard/screenshot.png
```

### Grabar video de la pantalla
```powershell
# Grabar 30 segundos
adb shell screenrecord /sdcard/demo.mp4 --time-limit 30

# Descargar el video
adb pull /sdcard/demo.mp4
```

## 🎨 Recursos

### Generar iconos
```powershell
# Usa Android Studio:
# Clic derecho en res > New > Image Asset
```

### Ver densidades de recursos
```
mdpi: 1x (48x48)
hdpi: 1.5x (72x72)
xhdpi: 2x (96x96)
xxhdpi: 3x (144x144)
xxxhdpi: 4x (192x192)
```

---

## 💡 Tips Rápidos

1. **Sincronizar Gradle**: `File > Sync Project with Gradle Files`
2. **Limpiar proyecto**: `Build > Clean Project`
3. **Reconstruir**: `Build > Rebuild Project`
4. **Ver estructura**: `View > Tool Windows > Project`
5. **Buscar en archivos**: `Ctrl + Shift + F`
6. **Buscar archivo**: `Ctrl + Shift + N`
7. **Buscar clase**: `Ctrl + N`
8. **Ir a definición**: `Ctrl + B`
9. **Renombrar**: `Shift + F6`
10. **Formatear código**: `Ctrl + Alt + L`

---

¡Guarda este archivo como referencia rápida! 🚀

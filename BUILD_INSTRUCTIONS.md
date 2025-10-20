# Guía de Compilación y Ejecución - AppGato

## Prerrequisitos

1. **Instalar Android Studio**
   - Descarga desde: https://developer.android.com/studio
   - Versión recomendada: Hedgehog (2023.1.1) o superior

2. **Configurar SDK de Android**
   - Android Studio instalará automáticamente el SDK
   - Versión mínima requerida: API 24 (Android 7.0)
   - Versión target: API 34 (Android 14)

## Pasos para Abrir y Compilar el Proyecto

### 1. Abrir el Proyecto

```
1. Abre Android Studio
2. En la pantalla de bienvenida, selecciona "Open"
3. Navega a la carpeta: C:\Users\jqnfu\Desktop\Proyectos\AppGato
4. Clic en "OK"
```

### 2. Sincronizar Gradle

Cuando el proyecto se abra por primera vez:
- Android Studio mostrará un banner "Gradle files have changed"
- Clic en "Sync Now"
- Espera a que termine la sincronización (puede tomar 2-5 minutos la primera vez)

### 3. Agregar el Logo (Ver LOGO_INSTRUCTIONS.md)

Antes de compilar, sigue las instrucciones en `LOGO_INSTRUCTIONS.md` para agregar el logo del gato a la aplicación.

### 4. Compilar y Ejecutar

**Opción A: Usar un Dispositivo Físico**

1. Habilita "Opciones de desarrollador" en tu teléfono Android:
   - Ve a Configuración > Acerca del teléfono
   - Toca 7 veces en "Número de compilación"
2. Habilita "Depuración USB" en Opciones de desarrollador
3. Conecta el teléfono a la PC con un cable USB
4. Autoriza la depuración USB en el teléfono
5. En Android Studio, selecciona tu dispositivo en la lista desplegable
6. Clic en el botón verde "Run" ▶️ o presiona `Shift + F10`

**Opción B: Usar el Emulador**

1. En Android Studio, ve a `Tools > Device Manager`
2. Clic en "Create Device"
3. Selecciona un dispositivo (recomendado: Pixel 5)
4. Selecciona una imagen del sistema (recomendado: API 33 o 34)
5. Descarga la imagen si es necesario
6. Clic en "Finish"
7. Inicia el emulador
8. En Android Studio, selecciona el emulador en la lista
9. Clic en "Run" ▶️

### 5. Generar APK para Instalación Manual

**APK Debug (para pruebas):**

```powershell
# Opción 1: Desde Android Studio
# 1. Build > Build Bundle(s) / APK(s) > Build APK(s)
# 2. Espera a que termine
# 3. Clic en "locate" en la notificación
# El APK estará en: app\build\outputs\apk\debug\app-debug.apk

# Opción 2: Desde terminal (si Gradle está configurado)
cd C:\Users\jqnfu\Desktop\Proyectos\AppGato
.\gradlew assembleDebug
```

**APK Release (para distribución):**

```powershell
# Desde Android Studio
# 1. Build > Generate Signed Bundle / APK
# 2. Selecciona APK
# 3. Crea un nuevo keystore o usa uno existente
# 4. Completa la información
# 5. Selecciona "release"
# 6. Clic en "Finish"
```

### 6. Instalar APK en un Dispositivo

```powershell
# Con el dispositivo conectado por USB
adb install app\build\outputs\apk\debug\app-debug.apk

# O simplemente envía el archivo APK al teléfono y ábrelo
```

## Solución de Problemas Comunes

### Error: "SDK location not found"

**Solución:**
Crea un archivo `local.properties` en la raíz del proyecto con:
```
sdk.dir=C\:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk
```
(Reemplaza TU_USUARIO con tu nombre de usuario)

### Error: "Gradle sync failed"

**Solución:**
1. File > Invalidate Caches / Restart
2. Reinicia Android Studio
3. Sync again

### Error: "Build failed"

**Solución:**
1. Build > Clean Project
2. Build > Rebuild Project
3. Verifica que tengas internet para descargar dependencias

### El logo no aparece

**Solución:**
Sigue las instrucciones en `LOGO_INSTRUCTIONS.md` para agregar correctamente los iconos del logo.

### Las notificaciones no funcionan en el emulador

**Solución:**
1. Asegúrate de que el emulador tenga Google Play Services
2. Otorga permisos de notificaciones manualmente en:
   Configuración > Apps > AppGato > Permisos > Notificaciones

## Estructura de Archivos Importantes

```
AppGato/
├── app/
│   ├── build.gradle              # Configuración de dependencias
│   └── src/main/
│       ├── AndroidManifest.xml   # Configuración de la app
│       ├── java/com/appgato/     # Código fuente Kotlin
│       └── res/                  # Recursos (layouts, strings, icons)
├── build.gradle                  # Configuración del proyecto
├── settings.gradle               # Módulos del proyecto
└── README.md                     # Documentación principal
```

## Próximos Pasos Después de Compilar

1. **Primera ejecución**: La app te pedirá el nombre del gato
2. **Prueba el contador**: Incrementa/decrementa porciones y guarda
3. **Configura horarios**: Ve al menú y agrega horarios de comida
4. **Verifica notificaciones**: Espera a la hora programada o adelanta la hora del sistema
5. **Revisa el log semanal**: Guarda varios días y verifica el historial

## Necesitas Ayuda?

- **Documentación oficial de Android**: https://developer.android.com
- **Stack Overflow**: https://stackoverflow.com/questions/tagged/android
- **Android Studio User Guide**: https://developer.android.com/studio/intro

---

¡Listo! Tu aplicación AppGato debería compilar sin errores. Si encuentras algún problema, revisa la sección de "Solución de Problemas" o abre un issue en GitHub.

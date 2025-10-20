# 📖 Guía Paso a Paso - Android Studio

## 🚀 Inicio Rápido - 5 Pasos

### 1️⃣ Agregar el Logo del Gato
```powershell
# Coloca logo_gato.png en la carpeta del proyecto y ejecuta:
generate_icons.bat
```

### 2️⃣ Limpiar Archivos Innecesarios
```powershell
# Ejecuta para eliminar archivos temporales y de ejemplo:
clean_project.bat
```

### 3️⃣ Abrir en Android Studio
```
File > Open > Selecciona: C:\Users\jqnfu\Desktop\Proyectos\AppGato
```

### 4️⃣ Sincronizar Gradle
```
Espera a que termine la sincronización automática (2-5 minutos)
O manualmente: File > Sync Project with Gradle Files
```

### 5️⃣ Compilar y Ejecutar
```
Clic en el botón ▶️ Run o presiona Shift+F10
```

---

## 📋 Instrucciones Detalladas para Android Studio

### Paso 1: Preparación del Proyecto

#### A. Agregar el Logo (RECOMENDADO)
1. Guarda la imagen del gato como `logo_gato.png`
2. Colócala en: `C:\Users\jqnfu\Desktop\Proyectos\AppGato\`
3. Doble clic en: `generate_icons.bat`
4. Espera a que termine el proceso
5. Verifica que se crearon los archivos en:
   ```
   app/src/main/res/mipmap-*/ic_launcher.png
   app/src/main/res/mipmap-*/ic_launcher_round.png
   ```

#### B. Limpiar Archivos Innecesarios
1. Doble clic en: `clean_project.bat`
2. Confirma que se eliminaron:
   - Carpetas `build/`
   - Carpetas `.gradle/`
   - Archivos `.iml`
   - Archivo `local.properties`

---

### Paso 2: Abrir el Proyecto en Android Studio

#### A. Verificar Requisitos
Antes de abrir, asegúrate de tener instalado:
- ✅ **Android Studio**: Hedgehog o superior (2023.1.1+)
- ✅ **JDK**: OpenJDK 17 (incluido con Android Studio)
- ✅ **Android SDK**: API Level 34 (Android 14)

#### B. Abrir el Proyecto
1. Abre Android Studio
2. Si es la primera vez:
   - Clic en: **"Open"**
3. Si ya tienes otro proyecto abierto:
   - `File` > `Open...`
4. Navega a: `C:\Users\jqnfu\Desktop\Proyectos\AppGato`
5. Selecciona la carpeta `AppGato` (la que contiene `build.gradle`)
6. Clic en **"OK"**

#### C. Esperar la Sincronización Inicial
1. Android Studio detectará el proyecto Gradle
2. Verás un mensaje: **"Gradle project sync in progress..."**
3. Duración: 2-5 minutos (primera vez)
4. Espera a que aparezca: **"BUILD SUCCESSFUL"**

**Si aparece un error de sincronización:**
```
1. Clic en: "Try Again"
2. O: File > Sync Project with Gradle Files
3. O: File > Invalidate Caches / Restart > Invalidate and Restart
```

---

### Paso 3: Configurar el SDK y Dependencias

#### A. Verificar el SDK de Android
1. Ve a: `File` > `Project Structure` > `Project`
2. Verifica:
   - **Android Gradle Plugin Version**: 8.1.0
   - **Gradle Version**: 8.0
3. Ve a: `SDK Location`
4. Asegúrate de que la ruta del SDK es correcta:
   ```
   C:\Users\jqnfu\AppData\Local\Android\Sdk
   ```

#### B. Descargar SDK Components (si es necesario)
1. Ve a: `Tools` > `SDK Manager`
2. En la pestaña **"SDK Platforms"**, marca:
   - ✅ Android 14.0 (API Level 34)
   - ✅ Android 13.0 (API Level 33)
   - ✅ Android 7.0 (API Level 24) - mínimo requerido
3. En la pestaña **"SDK Tools"**, verifica:
   - ✅ Android SDK Build-Tools 34.0.0
   - ✅ Android Emulator
   - ✅ Android SDK Platform-Tools
4. Clic en **"Apply"** y espera la descarga

---

### Paso 4: Resolver Errores Comunes

#### Error 1: "SDK location not found"
**Solución:**
1. Crea el archivo: `AppGato/local.properties`
2. Agrega esta línea (ajusta la ruta si es necesario):
   ```properties
   sdk.dir=C\:\\Users\\jqnfu\\AppData\\Local\\Android\\Sdk
   ```
3. Guarda y sincroniza de nuevo

#### Error 2: "Unsupported Gradle version"
**Solución:**
1. Ve a: `File` > `Settings` > `Build, Execution, Deployment` > `Build Tools` > `Gradle`
2. En "Use Gradle from", selecciona: **"gradle-wrapper.properties file"**
3. Clic en **"OK"**
4. Sincroniza: `File` > `Sync Project with Gradle Files`

#### Error 3: "Unable to resolve dependency"
**Solución:**
1. Ve a: `File` > `Settings` > `Build, Execution, Deployment` > `Gradle`
2. Marca: **"Offline work"** - Desmárcalo si está marcado
3. Verifica tu conexión a internet
4. Sincroniza de nuevo

#### Error 4: Errores de Kotlin
**Solución:**
1. Ve a: `File` > `Settings` > `Build, Execution, Deployment` > `Compiler` > `Kotlin Compiler`
2. Verifica que **"Language version"** sea: 1.8 o superior
3. Clic en **"OK"** y recompila

---

### Paso 5: Compilar el Proyecto

#### A. Limpiar el Proyecto
1. Ve a: `Build` > `Clean Project`
2. Espera a que termine (30-60 segundos)

#### B. Compilar (Build)
1. Ve a: `Build` > `Make Project`
2. O presiona: `Ctrl + F9`
3. Espera el mensaje: **"BUILD SUCCESSFUL"**

**Si hay errores de compilación:**
- Revisa la pestaña **"Build"** en la parte inferior
- Clic en cada error para ver detalles
- Errores comunes ya están resueltos en el código

---

### Paso 6: Ejecutar la Aplicación

#### A. Configurar un Emulador (si no tienes uno)
1. Ve a: `Tools` > `Device Manager`
2. Clic en: **"Create Device"**
3. Selecciona: **"Phone"** > **"Pixel 5"** > **"Next"**
4. Descarga e instala: **"Android 14.0 (API 34)"**
5. Clic en: **"Next"** > **"Finish"**

#### B. Ejecutar en Emulador
1. Selecciona el emulador en la barra superior
2. Clic en el botón **▶️ Run**
3. O presiona: `Shift + F10`
4. Espera a que el emulador inicie (1-2 minutos primera vez)
5. La app se instalará y abrirá automáticamente

#### C. Ejecutar en Dispositivo Físico
1. En tu teléfono Android:
   - Ve a: `Configuración` > `Acerca del teléfono`
   - Toca 7 veces en: **"Número de compilación"**
   - Se activarán las **Opciones de desarrollador**
   - Ve a: `Configuración` > `Sistema` > `Opciones de desarrollador`
   - Activa: **"Depuración por USB"**
2. Conecta el teléfono a la PC con cable USB
3. En el teléfono, acepta: **"Permitir depuración USB"**
4. En Android Studio, selecciona tu dispositivo en la barra superior
5. Clic en **▶️ Run**

---

### Paso 7: Probar la Aplicación

#### A. Primera Ejecución
1. Al abrir la app por primera vez, verás:
   - Dialog solicitando el **nombre del gato**
   - Ingresa un nombre (ej: "Michi")
   - Clic en **"Guardar"**

#### B. Probar Funcionalidades
1. **Pantalla Principal (MainActivity)**:
   - Presiona **"+"** para incrementar porciones
   - Presiona **"-"** para decrementar
   - Verifica que el número cambia
   - Verifica la **animación de escala** al cambiar el número
   - Presiona **"Guardar"** para registrar el día
   - Presiona **"Menú"** para ver opciones

2. **Menú (MenuActivity)**:
   - Verifica la **animación en cascada** de las tarjetas
   - Presiona cada opción y verifica que navega:
     - **"Configurar Porciones por Día"**
     - **"Configurar Horarios de Comida"**
     - **"Ver Registro Semanal"**
     - **"Acerca de las Notificaciones"**

3. **Configurar Porciones por Día**:
   - Cambia el número de porciones objetivo
   - Verifica que se guarda al regresar

4. **Configurar Horarios de Comida**:
   - Presiona **"+"** para agregar un horario
   - Selecciona una hora (ej: 8:00 AM)
   - Verifica que aparece en la lista
   - Presiona **"Editar"** para cambiar la hora
   - Presiona **"Eliminar"** para quitar un horario

5. **Ver Registro Semanal**:
   - Verifica que aparecen los días guardados
   - Verifica que muestra máximo 7 días
   - Verifica que los días antiguos se eliminan automáticamente

6. **Notificaciones**:
   - Espera a la hora configurada
   - Verifica que llega la notificación con:
     - Mensaje: "Es hora de darle comida a tu: [Nombre del gato], son las [Hora]"
     - Sonido y vibración

#### C. Probar Diseño Minimalista
1. Verifica los **efectos al presionar botones**:
   - Los botones deben reducirse ligeramente (escala 0.95x)
   - Debe sentirse fluido y táctil
2. Verifica las **transiciones entre pantallas**:
   - Animación de deslizamiento suave (300ms)
   - Sin saltos ni retrasos
3. Verifica la **animación del menú**:
   - Las tarjetas deben aparecer en cascada
   - Retraso de 80ms entre cada tarjeta

---

### Paso 8: Generar APK para Instalación

#### A. Compilar APK de Debug
1. Ve a: `Build` > `Build Bundle(s) / APK(s)` > `Build APK(s)`
2. Espera a que compile (1-3 minutos)
3. Verás una notificación: **"APK(s) generated successfully"**
4. Clic en: **"locate"** para abrir la carpeta
5. El APK está en:
   ```
   AppGato/app/build/outputs/apk/debug/app-debug.apk
   ```

#### B. Instalar APK en otro Dispositivo
1. Copia el archivo `app-debug.apk` a tu teléfono
2. En el teléfono:
   - Abre el archivo APK
   - Permite instalación de **"Fuentes desconocidas"** si es necesario
   - Clic en **"Instalar"**
3. La app estará en tu lista de aplicaciones

#### C. Generar APK Firmado (Release) - OPCIONAL
Para publicar en Google Play o distribuir oficialmente:
1. Ve a: `Build` > `Generate Signed Bundle / APK`
2. Selecciona: **"APK"** > **"Next"**
3. Crea un **Key Store** (almacén de claves):
   - Clic en: **"Create new..."**
   - Key store path: `C:\Users\jqnfu\Desktop\Proyectos\AppGato\keystore.jks`
   - Password: [elige una contraseña segura]
   - Alias: `appgato`
   - Validity: 25 años
   - First and Last Name: [tu nombre]
   - Clic en: **"OK"**
4. Selecciona el Key Store creado
5. Ingresa la contraseña
6. Selecciona: **"release"**
7. Marca: **"V1 (Jar Signature)"** y **"V2 (Full APK Signature)"**
8. Clic en: **"Finish"**
9. El APK firmado estará en:
   ```
   AppGato/app/release/app-release.apk
   ```

**⚠️ IMPORTANTE: Guarda el archivo `keystore.jks` y la contraseña de forma segura. Los necesitarás para futuras actualizaciones.**

---

## 🐛 Troubleshooting - Solución de Problemas

### Problema 1: Gradle Sync Falla
**Síntomas:**
```
Could not find com.android.tools.build:gradle:8.1.0
```

**Solución:**
1. Verifica tu conexión a internet
2. Ve a: `File` > `Settings` > `Build Tools` > `Gradle`
3. Desmarca: **"Offline work"**
4. Clic en: `File` > `Sync Project with Gradle Files`

---

### Problema 2: "Cannot resolve symbol R"
**Síntomas:**
- Errores en `R.layout.activity_main`, `R.string.app_name`, etc.

**Solución:**
1. `Build` > `Clean Project`
2. `Build` > `Rebuild Project`
3. Si persiste:
   - `File` > `Invalidate Caches / Restart` > `Invalidate and Restart`

---

### Problema 3: Emulador no Inicia
**Síntomas:**
- El emulador se queda en pantalla negra
- Error: "Emulator: Process finished with exit code 1"

**Solución:**
1. Ve a: `Tools` > `Device Manager`
2. Clic en ⚙️ junto a tu emulador > `Wipe Data`
3. O crea un nuevo emulador con configuración diferente

---

### Problema 4: App se Cierra (Crash) al Abrir
**Síntomas:**
- La app se instala pero se cierra inmediatamente

**Solución:**
1. Ve a: `View` > `Tool Windows` > `Logcat`
2. Busca el error en rojo
3. Copia el error y busca la solución
4. Errores comunes:
   - **"Permission denied"**: Verifica permisos en `AndroidManifest.xml`
   - **"ClassNotFoundException"**: Verifica que todos los archivos Kotlin estén en el paquete correcto

---

### Problema 5: Notificaciones no Llegan
**Síntomas:**
- Configuraste un horario pero no llega la notificación

**Solución:**
1. En Android 13+, necesitas **permiso de notificaciones**:
   - Ve a: Configuración del teléfono > Aplicaciones > AppGato > Permisos
   - Activa: **"Notificaciones"**
2. Verifica que el horario está guardado:
   - Abre la app > Menú > Configurar Horarios
   - Confirma que aparece en la lista
3. Verifica la hora del sistema del dispositivo

---

## 📊 Estructura del Proyecto en Android Studio

```
AppGato/
├── 📁 app/
│   ├── 📁 src/
│   │   ├── 📁 main/
│   │   │   ├── 📁 java/com/appgato/
│   │   │   │   ├── 📄 MainActivity.kt           (Pantalla principal)
│   │   │   │   ├── 📄 MenuActivity.kt          (Menú)
│   │   │   │   ├── 📄 PortionsPerDayActivity.kt
│   │   │   │   ├── 📄 MealTimesActivity.kt
│   │   │   │   ├── 📄 WeeklyLogActivity.kt
│   │   │   │   ├── 📄 NotificationsActivity.kt
│   │   │   │   ├── 📁 database/
│   │   │   │   │   ├── 📄 AppDatabase.kt
│   │   │   │   │   ├── 📄 DailyLog.kt
│   │   │   │   │   ├── 📄 DailyLogDao.kt
│   │   │   │   │   ├── 📄 MealTime.kt
│   │   │   │   │   └── 📄 MealTimeDao.kt
│   │   │   │   └── 📁 utils/
│   │   │   │       ├── 📄 PreferencesManager.kt
│   │   │   │       ├── 📄 NotificationHelper.kt
│   │   │   │       ├── 📄 AlarmReceiver.kt
│   │   │   │       └── 📄 BootReceiver.kt
│   │   │   ├── 📁 res/
│   │   │   │   ├── 📁 layout/                  (8 archivos XML)
│   │   │   │   ├── 📁 values/
│   │   │   │   │   ├── 📄 colors.xml          (25+ colores)
│   │   │   │   │   ├── 📄 strings.xml
│   │   │   │   │   ├── 📄 themes.xml          (Tema minimalista)
│   │   │   │   │   └── 📄 styles.xml          (13 estilos)
│   │   │   │   ├── 📁 anim/                   (13 animaciones)
│   │   │   │   ├── 📁 animator/               (2 animadores)
│   │   │   │   ├── 📁 drawable/               (2 drawables)
│   │   │   │   └── 📁 mipmap-*/               (Íconos generados)
│   │   │   └── 📄 AndroidManifest.xml
│   │   └── 📁 test/                           (Tests unitarios)
│   ├── 📄 build.gradle                        (Dependencias del módulo)
│   └── 📄 proguard-rules.pro
├── 📁 gradle/                                 (Gradle Wrapper)
├── 📄 build.gradle                            (Config del proyecto)
├── 📄 settings.gradle                         (Módulos del proyecto)
├── 📄 gradle.properties                       (Propiedades de Gradle)
├── 📄 gradlew.bat                            (Script de Gradle para Windows)
├── 📄 generate_icons.py                       (Script Python)
├── 📄 generate_icons.bat                      (Script Windows)
├── 📄 clean_project.bat                       (Script limpieza)
├── 📄 clean_resources.py                      (Script limpieza recursos)
└── 📄 README.md                               (Este archivo)
```

---

## ✅ Checklist de Compilación

Antes de compilar, verifica:

- [ ] Logo del gato agregado (ejecutaste `generate_icons.bat`)
- [ ] Proyecto limpio (ejecutaste `clean_project.bat`)
- [ ] Android Studio abierto con el proyecto
- [ ] Gradle sincronizado exitosamente
- [ ] SDK de Android instalado (API 34)
- [ ] Emulador o dispositivo conectado
- [ ] Sin errores en la pestaña "Build"
- [ ] `Build > Make Project` completado

---

## 🎉 ¡Listo para Compilar!

Si completaste todos los pasos:

1. ✅ Logo agregado
2. ✅ Proyecto limpio
3. ✅ Android Studio configurado
4. ✅ Gradle sincronizado
5. ✅ Sin errores de compilación

**¡Presiona el botón ▶️ Run y disfruta de tu app!**

---

*Última actualización: Octubre 2025*
*Guía completa para Android Studio*

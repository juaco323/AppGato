# AppGato - Aplicación de Conteo de Comidas para Gatos 🐱

Una aplicación Android **minimalista** con **animaciones fluidas** para registrar y recordar las comidas de tu gato.

## 🎨 Características de Diseño

- **Diseño Minimalista**: Colores suaves (morado #8B7BA8, rosa #C9A1C1), tipografía limpia
- **Animaciones Fluidas**: 
  - Efectos táctiles al presionar botones (escala 0.95x)
  - Transiciones suaves entre pantallas (300ms)
  - Animación en cascada del menú con retrasos de 80ms
  - Contador animado con efecto de escala
- **Material Design 3**: Tarjetas con elevación, bordes redondeados (16-24dp)
- **Tema Sin ActionBar**: Barra de estado transparente con iconos oscuros

📖 **Lee `DISENO_MINIMALISTA.md` para detalles completos**

## 🚀 Características Funcionales

- **Primera configuración**: Al abrir la app por primera vez, se solicita el nombre del gato
- **Contador de porciones**: Interfaz simple para incrementar/decrementar el conteo diario
- **Logo personalizado**: Ícono del gato visible en launcher y dentro de la app ✅
- **Persistencia de datos**: Todos los datos se guardan automáticamente (Room Database)
- **Registro semanal**: Mantiene historial de los últimos 7 días (se elimina automáticamente después de 7 días)
- **Horarios de comida**: Configura múltiples horarios para las comidas
- **Notificaciones EN TIEMPO REAL**: Alarmas de máxima prioridad que despiertan el dispositivo ⚡
- **Reinicio automático**: Las alarmas se reprograman automáticamente después de reiniciar el dispositivo

📖 **Ver `NOTIFICACIONES_TIEMPO_REAL.md` para detalles del sistema de notificaciones**

## 📋 Requisitos

- Android Studio Hedgehog o superior (2023.1.1+)
- Android SDK 24+ (Android 7.0) hasta SDK 34 (Android 14)
- Gradle 8.6
- Kotlin 1.9.22
- Java 17 (incluido en Android Studio)
- Python 3.7+ con Pillow (para scripts de generación de íconos)

⚠️ **IMPORTANTE**: Si la app se cierra al abrirla, lee `SOLUCION_CRASH.md`

## ⚡ INICIO RÁPIDO (3 Minutos)

### 1️⃣ Agregar el Logo (AUTOMÁTICO)
```powershell
# Coloca logo_gato.png en la carpeta del proyecto
# Doble clic en:
generate_icons.bat
```

### 2️⃣ Limpiar Proyecto (AUTOMÁTICO)
```powershell
# Doble clic en:
clean_project.bat
```

### 3️⃣ Abrir en Android Studio
```
File > Open > Selecciona: C:\Users\jqnfu\Desktop\Proyectos\AppGato
```

### 4️⃣ Compilar y Ejecutar
```
Clic en el botón Run ▶️ (Shift + F10)
```

📖 **Instrucciones detalladas: `ANDROID_STUDIO_GUIDE.md`**

---

## 🛠️ Scripts Automáticos

### `generate_icons.py` / `generate_icons.bat`
Genera automáticamente todos los tamaños de iconos para Android:
- Crea 5 densidades (mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi)
- Genera íconos normales y redondos
- Optimiza transparencias
- Guarda en las carpetas correctas

**Uso:**
```powershell
# Método 1 (más fácil):
generate_icons.bat

# Método 2 (con Python):
python generate_icons.py logo_gato.png
```

### `clean_project.bat`
Elimina archivos temporales y de compilación:
- Carpetas `build/`, `.gradle/`, `.idea/`
- Archivos `*.iml`, `local.properties`
- Capturas y logs
- **Conserva todo el código fuente**

**Uso:**
```powershell
clean_project.bat
```

### `clean_resources.py`
Elimina archivos XML de ejemplo innecesarios:
- Layouts por defecto
- Drawables de ejemplo
- Temas antiguos
- **Conserva los layouts y recursos usados por la app**

**Uso:**
```powershell
python clean_resources.py
```

---

## 📦 Instalación y Compilación

### Opción 1: Abrir en Android Studio (RECOMENDADO)

1. Abre Android Studio
2. Selecciona "Open"
3. Navega a la carpeta `AppGato`
4. Espera a que Gradle sincronice (2-5 minutos primera vez)
5. Conecta un dispositivo Android o inicia un emulador
6. Clic en el botón "Run" (▶️) o presiona `Shift + F10`

### Opción 2: Compilar desde línea de comandos

```powershell
# En la carpeta raíz del proyecto
cd C:\Users\jqnfu\Desktop\Proyectos\AppGato

# Compilar APK debug
.\gradlew assembleDebug

# El APK se generará en:
# app\build\outputs\apk\debug\app-debug.apk
```

### Opción 3: Generar APK Release

```powershell
# Generar APK Release
.\gradlew assembleRelease

# O desde Android Studio:
# Build > Build Bundle(s) / APK(s) > Build APK(s)
```

## Estructura del Proyecto

```
AppGato/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/appgato/
│   │       │   ├── MainActivity.kt
│   │       │   ├── MenuActivity.kt
│   │       │   ├── PortionsPerDayActivity.kt
│   │       │   ├── MealTimesActivity.kt
│   │       │   ├── WeeklyLogActivity.kt
│   │       │   ├── NotificationsActivity.kt
│   │       │   ├── data/
│   │       │   │   ├── DailyLog.kt
│   │       │   │   ├── MealTime.kt
│   │       │   │   ├── DailyLogDao.kt
│   │       │   │   ├── MealTimeDao.kt
│   │       │   │   ├── AppDatabase.kt
│   │       │   │   └── PreferencesManager.kt
│   │       │   ├── notifications/
│   │       │   │   └── NotificationHelper.kt
│   │       │   └── receivers/
│   │       │       ├── AlarmReceiver.kt
│   │       │       └── BootReceiver.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   ├── values/
│   │       │   └── drawable/
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## Uso de la Aplicación

### Primera vez
1. Abre la aplicación
2. Ingresa el nombre de tu gato cuando se solicite
3. Presiona "Guardar"

### Uso diario
1. **Pantalla principal**: Incrementa o decrementa el contador de porciones
2. **Guardar**: Presiona "Guardar y actualizar" para guardar el día actual
3. **Menú**: Accede a opciones adicionales

### Configuración
- **Porciones por día**: Define cuántas porciones diarias debe comer tu gato
- **Horarios de comida**: Agrega/edita/elimina horarios para notificaciones
- **Registro semanal**: Consulta el historial de los últimos 7 días
- **Notificaciones**: Información sobre cómo funcionan las notificaciones

## Permisos

La aplicación requiere los siguientes permisos:
- `POST_NOTIFICATIONS`: Para mostrar notificaciones de recordatorio
- `SCHEDULE_EXACT_ALARM`: Para programar alarmas exactas
- `RECEIVE_BOOT_COMPLETED`: Para reprogramar alarmas después de reiniciar
- `VIBRATE`: Para vibrar con las notificaciones

## Tecnologías Utilizadas

- **Lenguaje**: Kotlin
- **Base de datos**: Room (SQLite)
- **Persistencia**: SharedPreferences
- **Notificaciones**: AlarmManager + NotificationManager
- **UI**: Material Design Components
- **Arquitectura**: MVVM simplificado
- **Async**: Coroutines

## Solución de Problemas

### Las notificaciones no aparecen
1. Verifica que los permisos de notificaciones estén habilitados en la configuración del sistema
2. Asegúrate de haber agregado al menos un horario de comida
3. En Android 12+, verifica el permiso de alarmas exactas

### Los datos no se guardan
1. Presiona "Guardar y actualizar" en la pantalla principal
2. Verifica que la app tenga permisos de almacenamiento

### La app no compila
1. Sincroniza el proyecto con Gradle: `File > Sync Project with Gradle Files`
2. Limpia el proyecto: `Build > Clean Project`
3. Reconstruye: `Build > Rebuild Project`

## Próximas Mejoras (Roadmap)

- [ ] Agregar gráficos de estadísticas
- [ ] Soporte para múltiples gatos
- [ ] Exportar/importar datos
- [ ] Widget de escritorio
- [ ] Tema oscuro/claro
- [ ] Recordatorios de visitas al veterinario

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## Contacto

Para reportar bugs o sugerir mejoras, por favor abre un issue en el repositorio de GitHub.

---

**Versión**: 1.0  
**Última actualización**: Octubre 2025

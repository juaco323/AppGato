# 🎨 Guía Completa para Agregar el Logo del Gato

## 🚀 Método Automático (RECOMENDADO)

### Opción 1: Usar el Script de Python

#### Paso 1: Preparar la imagen
1. Guarda la imagen del gato que adjuntaste como `logo_gato.png`
2. Colócala en la carpeta raíz del proyecto AppGato:
   ```
   C:\Users\jqnfu\Desktop\Proyectos\AppGato\logo_gato.png
   ```

#### Paso 2: Instalar Python (si no lo tienes)
1. Descarga desde: https://www.python.org/downloads/
2. Durante la instalación, marca: ☑️ "Add Python to PATH"
3. Instala normalmente

#### Paso 3: Ejecutar el script automático
**Opción A - Doble clic (más fácil):**
```
1. Abre la carpeta del proyecto
2. Doble clic en: generate_icons.bat
3. Espera a que termine
4. ¡Listo!
```

**Opción B - Línea de comandos:**
```powershell
# En PowerShell o CMD, navega a la carpeta del proyecto:
cd C:\Users\jqnfu\Desktop\Proyectos\AppGato

# Ejecuta el script:
python generate_icons.py logo_gato.png
```

#### Paso 4: Limpiar el proyecto (opcional)
```powershell
# Doble clic en:
clean_project.bat

# O en línea de comandos:
.\clean_project.bat
```

#### Paso 5: Abrir en Android Studio
1. Abre Android Studio
2. Open Project > Selecciona la carpeta AppGato
3. Sync Project with Gradle Files
4. ¡Los íconos ya están aplicados!

---

## 📱 Método Manual en Android Studio

### Si prefieres usar Android Studio Image Asset:

#### Paso 1: Abrir Image Asset Studio
1. Abre el proyecto en Android Studio
2. Clic derecho en `app/src/main/res`
3. Selecciona: `New` > `Image Asset`

#### Paso 2: Configurar el Foreground (imagen del gato)
1. En "Icon Type", selecciona: `Launcher Icons (Adaptive and Legacy)`
2. En "Foreground Layer":
   - Source Asset Type: `Image`
   - Path: Clic en 📁 y selecciona la imagen del gato
   - Trim: `Yes`
   - Resize: Ajusta con el slider hasta que se vea bien (~80%)
   - Asset Type: `Image`

#### Paso 3: Configurar el Background (color rosa)
1. En "Background Layer":
   - Source Asset Type: `Color`
   - Color: `#FFC9A1C1` (rosa)

#### Paso 4: Preview y Generar
1. Revisa el preview en la derecha
2. Verifica que se vea bien en:
   - Circle
   - Square
   - Rounded Square
   - Full Bleed Layers
3. Clic en `Next`
4. Clic en `Finish`

#### Paso 5: Limpiar y Compilar
1. `Build` > `Clean Project`
2. `Build` > `Rebuild Project`
3. Ejecuta la app

---

## 🛠️ Lo que Hace el Script Automático

El script `generate_icons.py` hace lo siguiente:

1. ✅ Lee la imagen del logo del gato
2. ✅ La convierte a RGBA (con transparencia)
3. ✅ Genera 5 versiones en diferentes tamaños:
   - **mdpi**: 48x48px
   - **hdpi**: 72x72px
   - **xhdpi**: 96x96px
   - **xxhdpi**: 144x144px
   - **xxxhdpi**: 192x192px
4. ✅ Crea dos versiones de cada tamaño:
   - `ic_launcher.png` (ícono normal)
   - `ic_launcher_round.png` (ícono circular)
5. ✅ Las guarda en las carpetas correctas:
   ```
   app/src/main/res/
   ├── mipmap-mdpi/
   ├── mipmap-hdpi/
   ├── mipmap-xhdpi/
   ├── mipmap-xxhdpi/
   └── mipmap-xxxhdpi/
   ```

---

## 🧹 Limpieza de Archivos Innecesarios

El script `clean_project.bat` elimina:

❌ **Carpetas temporales:**
- `build/` (archivos compilados)
- `.gradle/` (caché de Gradle)
- `.idea/` (configuración de Android Studio)
- `captures/` (capturas de pantalla)

❌ **Archivos temporales:**
- `*.iml` (módulos de IntelliJ)
- `local.properties` (configuración local)
- `*~` (respaldos)
- `.DS_Store` (Mac)

✅ **Lo que NO se elimina (se conserva):**
- Todo el código fuente (`app/src/`)
- Archivos de configuración del proyecto (`build.gradle`, etc.)
- Documentación (`.md`)
- Scripts (`.py`, `.bat`)

---

## 🔍 Archivos del Proyecto - Antes y Después de la Limpieza

### ANTES (archivos innecesarios marcados con ❌):
```
AppGato/
├── ❌ .gradle/              (caché de Gradle)
├── ❌ .idea/                (configuración IDE)
├── ❌ build/                (archivos compilados)
├── ❌ *.iml                 (módulos IntelliJ)
├── ❌ local.properties      (config local)
├── app/
│   ├── ❌ build/            (compilados del módulo)
│   ├── ❌ *.iml
│   └── src/                 (código fuente - SE CONSERVA)
├── gradle/                  (SE CONSERVA)
├── build.gradle             (SE CONSERVA)
└── settings.gradle          (SE CONSERVA)
```

### DESPUÉS (solo lo necesario):
```
AppGato/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/        (código Kotlin)
│   │       ├── res/         (recursos + íconos)
│   │       └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew.bat
├── generate_icons.py        (script generador)
├── generate_icons.bat       (script Windows)
├── clean_project.bat        (script limpieza)
└── README.md
```

---

## ⚡ Comandos Rápidos

### Generar íconos:
```powershell
# Windows (doble clic):
generate_icons.bat

# O con Python:
python generate_icons.py logo_gato.png
```

### Limpiar proyecto:
```powershell
# Windows (doble clic):
clean_project.bat
```

### Limpiar y compilar en Android Studio:
```
1. Build > Clean Project
2. File > Invalidate Caches / Restart
3. Build > Rebuild Project
```

---

## ✅ Verificación

Después de generar los íconos, verifica que existan estos archivos:

```
✓ app/src/main/res/mipmap-mdpi/ic_launcher.png
✓ app/src/main/res/mipmap-mdpi/ic_launcher_round.png
✓ app/src/main/res/mipmap-hdpi/ic_launcher.png
✓ app/src/main/res/mipmap-hdpi/ic_launcher_round.png
✓ app/src/main/res/mipmap-xhdpi/ic_launcher.png
✓ app/src/main/res/mipmap-xhdpi/ic_launcher_round.png
✓ app/src/main/res/mipmap-xxhdpi/ic_launcher.png
✓ app/src/main/res/mipmap-xxhdpi/ic_launcher_round.png
✓ app/src/main/res/mipmap-xxxhdpi/ic_launcher.png
✓ app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png
```

---

## 🐛 Solución de Problemas

### Error: "Python no está instalado"
**Solución:**
1. Descarga Python: https://www.python.org/downloads/
2. Durante instalación: marca "Add Python to PATH"
3. Reinicia CMD/PowerShell

### Error: "No module named 'PIL'"
**Solución:**
```powershell
pip install Pillow
```

### Error: "No se encuentra la imagen"
**Solución:**
1. Verifica que el archivo existe
2. Verifica el nombre: `logo_gato.png`
3. Verifica la ruta completa
4. O especifica la ruta:
   ```powershell
   python generate_icons.py "C:\ruta\completa\al\logo.png"
   ```

### Los íconos no aparecen en la app
**Solución:**
1. `Build` > `Clean Project`
2. `File` > `Invalidate Caches / Restart`
3. Desinstala la app del dispositivo/emulador
4. Vuelve a compilar e instalar

---

## 📦 Requisitos del Script

### Python
- **Versión**: 3.7 o superior
- **Descarga**: https://www.python.org/downloads/

### Pillow (PIL)
- **Instalación**: `pip install Pillow`
- **Uso**: Procesamiento de imágenes

---

## 🎯 Resumen Rápido

**3 Pasos para agregar el logo:**

1. **Coloca** `logo_gato.png` en la carpeta del proyecto
2. **Doble clic** en `generate_icons.bat`
3. **Abre** el proyecto en Android Studio y compila

**¡Listo!** 🎉

---

## 📝 Notas Adicionales

- El script genera íconos con transparencia automáticamente
- Los íconos redondos (`ic_launcher_round.png`) tienen máscara circular
- Los tamaños están optimizados para todas las densidades de pantalla Android
- El color de fondo rosa (#FFC9A1C1) ya está configurado en los archivos XML adaptativos
- No necesitas modificar nada más, el `AndroidManifest.xml` ya apunta a estos íconos

---

**¿Necesitas ayuda?**
- Revisa la sección "Solución de Problemas" arriba
- Asegúrate de tener Python y Pillow instalados
- Verifica que la imagen del logo esté en la carpeta correcta

---

*Última actualización: Octubre 2025*
*Versión: 2.0 - Con scripts automáticos*

# 🤖 Scripts Automáticos - AppGato

Esta carpeta contiene scripts para automatizar tareas comunes del desarrollo Android.

## 📜 Lista de Scripts

| Script | Descripción | Uso |
|--------|-------------|-----|
| `generate_icons.py` | Genera íconos en todos los tamaños | `python generate_icons.py logo_gato.png` |
| `generate_icons.bat` | Versión Windows del generador | Doble clic |
| `clean_project.bat` | Limpia archivos temporales | Doble clic |
| `clean_resources.py` | Limpia recursos innecesarios | `python clean_resources.py` |

---

## 🖼️ generate_icons.py / generate_icons.bat

### ¿Qué hace?
Genera automáticamente todos los tamaños de íconos necesarios para Android desde una imagen fuente.

### Requisitos
- Python 3.7+
- Pillow: `pip install Pillow`

### Uso

#### Opción A - Script Windows (Más Fácil)
```powershell
# 1. Coloca logo_gato.png en la carpeta del proyecto
# 2. Doble clic en:
generate_icons.bat
```

#### Opción B - Script Python
```powershell
# Uso básico (busca logo.png, logo_gato.png, etc.)
python generate_icons.py

# Especificar ruta de imagen
python generate_icons.py logo_gato.png
python generate_icons.py "C:\ruta\a\imagen.png"
```

### ¿Qué genera?
Crea 10 archivos PNG en total (5 densidades × 2 variantes):

```
app/src/main/res/
├── mipmap-mdpi/
│   ├── ic_launcher.png (48x48)
│   └── ic_launcher_round.png (48x48)
├── mipmap-hdpi/
│   ├── ic_launcher.png (72x72)
│   └── ic_launcher_round.png (72x72)
├── mipmap-xhdpi/
│   ├── ic_launcher.png (96x96)
│   └── ic_launcher_round.png (96x96)
├── mipmap-xxhdpi/
│   ├── ic_launcher.png (144x144)
│   └── ic_launcher_round.png (144x144)
└── mipmap-xxxhdpi/
    ├── ic_launcher.png (192x192)
    └── ic_launcher_round.png (192x192)
```

### Características
- ✅ Redimensiona automáticamente
- ✅ Mantiene transparencias (RGBA)
- ✅ Crea versión circular para íconos redondos
- ✅ Optimiza calidad (LANCZOS)
- ✅ Guarda en carpetas correctas

---

## 🧹 clean_project.bat

### ¿Qué hace?
Elimina archivos temporales y de compilación para dejar el proyecto limpio.

### Uso
```powershell
# Doble clic en el archivo:
clean_project.bat

# O desde línea de comandos:
cd C:\Users\jqnfu\Desktop\Proyectos\AppGato
.\clean_project.bat
```

### ¿Qué elimina?

#### ❌ Archivos Temporales
```
build/                  (archivos compilados)
.gradle/                (caché de Gradle)
.idea/                  (configuración Android Studio)
*.iml                   (módulos IntelliJ)
local.properties        (configuración local)
captures/               (capturas de pantalla)
*~                      (respaldos)
.DS_Store              (archivos Mac)
```

#### ✅ Archivos Conservados
```
app/src/                (TODO el código fuente)
gradle/                 (Gradle wrapper)
build.gradle           (configuración del proyecto)
settings.gradle        (módulos)
gradle.properties      (propiedades)
*.md                   (documentación)
*.py, *.bat            (scripts)
```

### ¿Cuándo usarlo?
- ✅ Antes de abrir en Android Studio por primera vez
- ✅ Antes de subir a GitHub (elimina archivos locales)
- ✅ Después de cambiar versiones de Gradle
- ✅ Cuando Android Studio no sincroniza correctamente
- ✅ Para reducir tamaño de la carpeta del proyecto

---

## 🗑️ clean_resources.py

### ¿Qué hace?
Elimina archivos XML de ejemplo y recursos que no se usan en la app.

### Requisitos
- Python 3.7+

### Uso
```powershell
python clean_resources.py
```

### ¿Qué elimina?

#### ❌ Archivos Innecesarios
```
app/src/androidTest/java/com/example/    (tests de ejemplo)
app/src/test/java/com/example/           (tests de ejemplo)
app/src/main/res/layout/activity_first.xml
app/src/main/res/layout/activity_second.xml
app/src/main/res/layout/fragment_*.xml
app/src/main/res/navigation/             (navigation de ejemplo)
app/src/main/res/menu/menu_main.xml
app/src/main/res/drawable/ic_launcher_background.xml
app/src/main/res/drawable-v24/           (drawables antiguos)
app/src/main/res/values-night/           (tema oscuro, si no se usa)
```

#### ✅ Archivos Conservados (los que usa la app)
```
app/src/main/res/layout/
├── activity_main.xml
├── activity_menu.xml
├── activity_portions_per_day.xml
├── activity_meal_times.xml
├── activity_weekly_log.xml
├── activity_notifications.xml
├── item_meal_time.xml
└── item_daily_log.xml

app/src/main/res/values/
├── themes.xml
├── colors.xml
├── strings.xml
└── styles.xml

app/src/main/res/anim/        (13 animaciones)
app/src/main/res/animator/    (2 animadores)
app/src/main/res/drawable/    (2 drawables personalizados)
```

### ¿Cuándo usarlo?
- ✅ Después de crear el proyecto desde una plantilla
- ✅ Para limpiar archivos de ejemplo
- ✅ Para reducir tamaño del proyecto
- ⚠️ **NO usarlo si personalizaste layouts adicionales**

---

## 🔄 Flujo de Trabajo Recomendado

### Primera Vez (Configuración Inicial)

```powershell
# 1. Agregar logo del gato
generate_icons.bat

# 2. Limpiar proyecto
clean_project.bat

# 3. Limpiar recursos innecesarios (opcional)
python clean_resources.py

# 4. Abrir en Android Studio
# File > Open > Selecciona carpeta AppGato

# 5. Esperar sincronización de Gradle

# 6. Compilar y ejecutar
# Clic en Run ▶️
```

### Antes de Subir a GitHub

```powershell
# 1. Limpiar archivos temporales
clean_project.bat

# 2. Verificar .gitignore
# (ya está configurado correctamente)

# 3. Commit y push
git add .
git commit -m "AppGato v1.0 con diseño minimalista"
git push
```

### Cuando Android Studio No Sincroniza

```powershell
# 1. Cerrar Android Studio

# 2. Limpiar proyecto
clean_project.bat

# 3. Reabrir Android Studio

# 4. File > Sync Project with Gradle Files

# 5. Si persiste:
# File > Invalidate Caches / Restart
```

---

## 🐛 Solución de Problemas

### Error: "Python no está instalado"
**Solución:**
```powershell
# Descarga Python desde:
https://www.python.org/downloads/

# Durante instalación, marca:
☑️ Add Python to PATH

# Reinicia CMD/PowerShell
```

### Error: "No module named 'PIL'"
**Solución:**
```powershell
pip install Pillow
```

### Error: "Permission denied" al ejecutar .bat
**Solución:**
```powershell
# Ejecuta PowerShell como Administrador
# O cambia política de ejecución:
Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned

# Luego ejecuta el script:
.\generate_icons.bat
```

### Los íconos no se generan
**Solución:**
```powershell
# Verifica que la imagen existe:
dir logo_gato.png

# Verifica que Pillow está instalado:
python -c "import PIL; print('OK')"

# Ejecuta con ruta completa:
python generate_icons.py "C:\ruta\completa\logo_gato.png"
```

### clean_project.bat no elimina archivos
**Solución:**
```powershell
# Ejecuta como Administrador:
# Clic derecho > "Ejecutar como administrador"

# O usa PowerShell:
Remove-Item -Recurse -Force build, .gradle, .idea
```

---

## 📊 Comparación de Métodos

### Agregar Logo

| Método | Tiempo | Dificultad | Resultado |
|--------|--------|------------|-----------|
| `generate_icons.bat` | 30 seg | ⭐ Fácil | ✅ Perfecto |
| Android Studio Image Asset | 2 min | ⭐⭐ Media | ✅ Perfecto |
| Manual (Photoshop/GIMP) | 10 min | ⭐⭐⭐⭐ Difícil | ✅ Perfecto |
| Herramientas online | 3 min | ⭐⭐ Media | ✅ Bueno |

**Recomendación:** Usa `generate_icons.bat` 🏆

---

### Limpiar Proyecto

| Método | Tiempo | Cobertura | Resultado |
|--------|--------|-----------|-----------|
| `clean_project.bat` | 10 seg | ✅ Completo | 🧹 Limpio |
| Build > Clean Project | 30 seg | ⚠️ Solo build/ | 🧹 Parcial |
| Manual | 5 min | ⚠️ Puede faltar | 🧹 Variable |
| Git clean | 20 seg | ⚠️ Solo archivos git | 🧹 Parcial |

**Recomendación:** Usa `clean_project.bat` 🏆

---

## 💡 Tips y Trucos

### Tip 1: Generar íconos con diferentes colores de fondo
```powershell
# Edita generate_icons.py línea ~50:
# Cambia el color de fondo en create_rounded_icon()
# Ejemplo: background_color = (255, 201, 161, 255)  # RGBA
```

### Tip 2: Excluir carpetas específicas de la limpieza
```powershell
# Edita clean_project.bat
# Comenta las líneas que no quieres eliminar con REM:
REM if exist ".idea" (
REM     echo Eliminando carpeta .idea/
REM     rmdir /s /q ".idea"
REM )
```

### Tip 3: Agregar más tamaños de íconos
```python
# Edita generate_icons.py
# Agrega más tamaños al diccionario ICON_SIZES:
ICON_SIZES = {
    'mipmap-mdpi': 48,
    'mipmap-hdpi': 72,
    'mipmap-xhdpi': 96,
    'mipmap-xxhdpi': 144,
    'mipmap-xxxhdpi': 192,
    'mipmap-custom': 256,  # Tamaño personalizado
}
```

### Tip 4: Verificar qué archivos se eliminarán antes de limpiar
```powershell
# En clean_project.bat, comenta las líneas rmdir y del
# Solo deja los echo para ver qué se eliminaría:

if exist "build" (
    echo Eliminando carpeta build/
    REM rmdir /s /q "build"
)
```

---

## ✅ Verificación Final

Después de ejecutar todos los scripts:

```powershell
# 1. Verifica que los íconos existen:
dir app\src\main\res\mipmap-*\ic_launcher*.png

# 2. Verifica que no hay carpetas temporales:
# (Estas NO deben existir:)
dir build        # ❌ No debe existir
dir .gradle      # ❌ No debe existir
dir .idea        # ❌ No debe existir

# 3. Verifica que el código fuente existe:
dir app\src\main\java\com\appgato\*.kt     # ✅ Debe existir
dir app\src\main\res\layout\*.xml          # ✅ Debe existir
```

---

## 📚 Documentación Adicional

- **`LOGO_INSTRUCTIONS.md`** - Guía completa para agregar el logo
- **`ANDROID_STUDIO_GUIDE.md`** - Guía paso a paso de Android Studio
- **`BUILD_INSTRUCTIONS.md`** - Instrucciones de compilación detalladas
- **`QUICK_START.md`** - Inicio rápido en 3 minutos

---

## 🎯 Resumen Rápido

### Para Agregar Logo:
```powershell
generate_icons.bat
```

### Para Limpiar Proyecto:
```powershell
clean_project.bat
```

### Para Limpiar Recursos:
```powershell
python clean_resources.py
```

**¡Eso es todo! 🎉**

---

*Última actualización: Octubre 2025*
*Scripts automáticos para AppGato v1.0*

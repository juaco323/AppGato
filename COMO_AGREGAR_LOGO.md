# 📱 Guía Completa: Cómo Agregar el Logo Manualmente en Android Studio

## 🎯 Método 1: Usando Asset Studio (RECOMENDADO)

### Paso 1: Abrir Asset Studio
1. **Abre tu proyecto** en Android Studio
2. En el panel izquierdo, navega a: `app > res`
3. **Click derecho** en la carpeta `res`
4. Selecciona: **New > Image Asset**

### Paso 2: Configurar el Logo
1. En la ventana que aparece:
   - **Icon Type**: Selecciona `Launcher Icons (Adaptive and Legacy)`
   - **Name**: Deja `ic_launcher`
   - **Foreground Layer**:
     * Source: Selecciona `Image`
     * Path: Click en el icono de carpeta 📁
     * Busca y selecciona tu archivo: `logo_gato.png`
   - **Background Layer**:
     * Color: Selecciona un color (ej: `#FFFFFF` para blanco)
     * O también usa una imagen de fondo si quieres

### Paso 3: Ajustar el Logo
1. **Resize**: Usa el slider para ajustar el tamaño (recomendado: 80-100%)
2. **Trim**: Deja marcado para recortar espacios vacíos
3. **Shape**: 
   - None (cuadrado)
   - Circle (redondo)
   - Squircle (squircle)
   - Rounded Square (cuadrado con esquinas redondeadas)

### Paso 4: Vista Previa
1. En la parte derecha verás cómo se ve el logo en:
   - Launcher (pantalla de inicio)
   - Round (redondo)
   - Google Play Store
   - Legacy (antiguo)

### Paso 5: Generar
1. Click en **Next**
2. Verás una lista de archivos que se crearán
3. Click en **Finish**
4. Android Studio generará automáticamente:
   - `mipmap-mdpi/ic_launcher.png` (48x48)
   - `mipmap-hdpi/ic_launcher.png` (72x72)
   - `mipmap-xhdpi/ic_launcher.png` (96x96)
   - `mipmap-xxhdpi/ic_launcher.png` (144x144)
   - `mipmap-xxxhdpi/ic_launcher.png` (192x192)
   - `mipmap-anydpi-v26/ic_launcher.xml`

---

## 🎯 Método 2: Copiar Manualmente los Archivos

### Paso 1: Preparar las Imágenes
Necesitas crear 5 versiones de tu logo en diferentes tamaños:
- **mdpi**: 48x48 px
- **hdpi**: 72x72 px
- **xhdpi**: 96x96 px
- **xxhdpi**: 144x144 px
- **xxxhdpi**: 192x192 px

### Paso 2: Usar el Script Python (YA LO TIENES)
```powershell
# En la carpeta del proyecto:
python generate_icons.py logo_gato.png
```

Esto generará automáticamente todas las versiones.

### Paso 3: Verificar que se Crearon
1. En Android Studio, en el panel izquierdo:
2. Expande: `app > res > mipmap-mdpi`
3. Deberías ver: `ic_launcher.png` y `ic_launcher_round.png`
4. Repite para: `mipmap-hdpi`, `mipmap-xhdpi`, `mipmap-xxhdpi`, `mipmap-xxxhdpi`

### Paso 4: Sync del Proyecto
1. Click en: **File > Sync Project with Gradle Files**
2. Espera a que termine (barra de progreso abajo)

---

## 🎯 Método 3: Arrastrar y Soltar

### Paso 1: Abrir el Explorador de Archivos
1. Abre el explorador de Windows
2. Navega a: `C:\Users\jqnfu\Desktop\Proyectos\AppGato`
3. Encuentra tu imagen: `logo_gato.png`

### Paso 2: Redimensionar la Imagen
Usa cualquier editor de imágenes para crear 5 versiones:
- `ic_launcher_48.png` → Renombrar a `ic_launcher.png`
- `ic_launcher_72.png` → Renombrar a `ic_launcher.png`
- etc.

### Paso 3: Copiar a las Carpetas
**Para mdpi (48x48)**:
1. Navega a: `app\src\main\res\mipmap-mdpi`
2. Arrastra tu imagen de 48x48 y renómbrala a: `ic_launcher.png`
3. Confirma reemplazar si existe

**Repite para cada densidad**:
- `mipmap-hdpi` → 72x72
- `mipmap-xhdpi` → 96x96
- `mipmap-xxhdpi` → 144x144
- `mipmap-xxxhdpi` → 192x192

### Paso 4: Refresh en Android Studio
1. Click derecho en la carpeta `res`
2. Selecciona: **Synchronize 'res'**

---

## ✅ Verificar que el Logo está Correctamente Instalado

### En Android Studio:
1. Abre: `app > manifests > AndroidManifest.xml`
2. Busca la línea:
   ```xml
   android:icon="@mipmap/ic_launcher"
   ```
3. Click en `ic_launcher` mientras mantienes `Ctrl` presionado
4. Debería abrirse y mostrarte las imágenes

### En el Código:
1. Abre cualquier layout (ej: `activity_main.xml`)
2. Busca:
   ```xml
   android:src="@mipmap/ic_launcher"
   ```
3. En la vista de diseño, deberías ver tu logo

---

## 🔄 Actualizar el Logo en el Teléfono

Después de agregar el logo manualmente:

### Paso 1: Limpiar el Proyecto
```
Build > Clean Project
```

### Paso 2: Reconstruir
```
Build > Rebuild Project
```
(Espera 1-2 minutos)

### Paso 3: Desinstalar la App Vieja
- En tu teléfono: Configuración > Apps > AppGato > Desinstalar
- O mantén presionado el ícono > Desinstalar

### Paso 4: Reinstalar
```
Run > Run 'app' (Shift + F10)
```

### Paso 5: Reiniciar el Teléfono (IMPORTANTE)
- Esto limpia la caché del launcher
- El nuevo logo debería aparecer ahora

---

## 🎨 OPCIÓN MÁS RÁPIDA: Usar el Asset Studio Ahora Mismo

### Instrucciones Paso a Paso con Capturas:

**1. En Android Studio:**
```
Click derecho en "res" → New → Image Asset
```

**2. En "Icon Type":**
```
Selecciona: Launcher Icons (Adaptive and Legacy)
```

**3. En "Foreground Layer":**
```
Path: Click en 📁
Busca: C:\Users\jqnfu\Desktop\Proyectos\AppGato\logo_gato.png
Resize: 85% (ajusta hasta que se vea bien)
```

**4. En "Background Layer":**
```
Color: #FFFFFF (blanco)
O usa: #F5F5F5 (gris muy claro)
```

**5. Shape:**
```
Selecciona: "None" o "Rounded Square"
```

**6. Click en "Next" y luego "Finish"**

¡LISTO! El logo se agregará automáticamente en todas las densidades.

---

## 🆘 Si Aún No Aparece el Logo

### Problema 1: Caché del Launcher
**Solución:**
```
1. Configuración > Apps > Busca tu "Launcher" (ej: "Inicio")
2. Almacenamiento > Borrar caché
3. Reinicia el teléfono
```

### Problema 2: Logo Transparente
Si tu logo tiene fondo transparente, el launcher puede mostrar solo el fondo.
**Solución:**
- Agrega un fondo de color en Asset Studio
- O edita `logo_gato.png` para que tenga fondo blanco

### Problema 3: Logo Muy Pequeño
El logo se ve muy chico en el ícono.
**Solución:**
- En Asset Studio, aumenta el "Resize" al 95-100%
- O edita la imagen para que el gato ocupe más espacio

---

## 📋 Checklist Final

Después de agregar el logo, verifica:
- [ ] Los archivos PNG existen en las 5 carpetas mipmap
- [ ] AndroidManifest.xml tiene `@mipmap/ic_launcher`
- [ ] Build > Clean Project ejecutado
- [ ] Build > Rebuild Project completado
- [ ] App desinstalada del teléfono
- [ ] Teléfono reiniciado
- [ ] App reinstalada desde Android Studio
- [ ] Logo visible en el launcher
- [ ] Logo visible dentro de la app

---

## 🎯 Resumen del Mejor Método

**RECOMENDACIÓN: Usa Asset Studio**
1. Click derecho en `res` → New → Image Asset
2. Selecciona tu `logo_gato.png`
3. Ajusta el tamaño con el slider
4. Click Next → Finish
5. Build > Clean Project
6. Build > Rebuild Project
7. Desinstala la app del teléfono
8. Reinicia el teléfono
9. Run > Run 'app'

**Resultado**: Logo perfectamente integrado en todas las densidades.

---

**Última actualización**: 20 de octubre de 2025  
**Estado**: Guía completa para agregar logo manualmente

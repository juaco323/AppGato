# 🎨 Guía de Animaciones Lottie - AppGato

## ✅ Cambios Implementados

### 1. **Dependencia Lottie Agregada**
```gradle
implementation 'com.airbnb.android:lottie:6.2.0'
```

### 2. **Crash de MealTimesActivity Corregido**
- Agregado manejo de excepciones try-catch
- Corregido el ID del MealTime después de inserción
- Agregado runOnUiThread para mostrar errores

### 3. **Logo del Gato Integrado**
- Los íconos ya están generados en todas las densidades (mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi)
- AndroidManifest.xml ya apunta a `@mipmap/ic_launcher` y `@mipmap/ic_launcher_round`
- Agregado LottieAnimationView con fallback al logo estático

---

## 🎬 Cómo Descargar Animaciones de LottieFiles

### Opción 1: Desde LottieFiles.com (RECOMENDADO)

1. **Ve a:** https://lottiefiles.com/
2. **Busca animaciones de gatos:**
   - Escribe "cat" en el buscador
   - Filtra por: "Free" para animaciones gratuitas
3. **Recomendaciones:**
   - [Cat Walking](https://lottiefiles.com/animations/cat-walking)
   - [Cute Cat](https://lottiefiles.com/animations/cute-cat)
   - [Cat Eating](https://lottiefiles.com/animations/cat-eating)
   - [Cat Sleeping](https://lottiefiles.com/animations/cat-sleeping)

4. **Descargar:**
   - Clic en la animación que te guste
   - Clic en botón **"Download"**
   - Selecciona: **"Lottie JSON"**
   - Guarda el archivo `.json`

5. **Instalar en el proyecto:**
   ```
   1. Renombra el archivo descargado a: cat_animation.json
   2. Copia el archivo a: app/src/main/res/raw/
   3. Reemplaza el archivo existente
   4. Sincroniza Gradle en Android Studio
   ```

---

### Opción 2: Animaciones Recomendadas para Botones

Para los botones (+, -, Guardar, Menú), busca:

1. **Button Press / Click Animation**
   - https://lottiefiles.com/search?q=button+press&category=animations

2. **Success Checkmark** (para botón Guardar)
   - https://lottiefiles.com/search?q=success+checkmark

3. **Menu Icon Animation**
   - https://lottiefiles.com/search?q=hamburger+menu

Descarga y coloca en `app/src/main/res/raw/`:
- `button_press.json` (ya existe un placeholder)
- `button_success.json`
- `menu_icon.json`

---

## 🔧 Cómo Aplicar Animaciones Lottie en Layouts

### Ejemplo 1: Ícono del Gato (Ya aplicado en activity_main.xml)

```xml
<com.airbnb.lottie.LottieAnimationView
    android:id="@+id/ivCatIcon"
    android:layout_width="120dp"
    android:layout_height="120dp"
    app:lottie_autoPlay="true"
    app:lottie_loop="true"
    app:lottie_rawRes="@raw/cat_animation"
    app:lottie_fallbackRes="@mipmap/ic_launcher"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toTopOf="parent" />
```

**Propiedades:**
- `lottie_autoPlay="true"` - Inicia automáticamente
- `lottie_loop="true"` - Repite en loop
- `lottie_rawRes="@raw/cat_animation"` - Archivo JSON de la animación
- `lottie_fallbackRes="@mipmap/ic_launcher"` - Imagen de respaldo si falla

---

### Ejemplo 2: Botón con Animación al Presionar

```xml
<FrameLayout
    android:layout_width="56dp"
    android:layout_height="56dp">
    
    <com.google.android.material.button.MaterialButton
        android:id="@+id/btnPlus"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:text="+"
        style="@style/Widget.AppGato.Button.Circle" />
    
    <com.airbnb.lottie.LottieAnimationView
        android:id="@+id/lottieButtonPress"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:lottie_rawRes="@raw/button_press"
        app:lottie_autoPlay="false"
        app:lottie_loop="false"
        android:clickable="false"
        android:focusable="false" />
</FrameLayout>
```

**En Kotlin (MainActivity.kt):**
```kotlin
binding.btnPlus.setOnClickListener {
    // Reproducir animación Lottie
    binding.lottieButtonPress.playAnimation()
    
    // Lógica del botón
    var current = prefsManager.currentPortions
    current++
    prefsManager.currentPortions = current
    updatePortionsDisplay()
}
```

---

### Ejemplo 3: Animación de Carga/Loading

```xml
<com.airbnb.lottie.LottieAnimationView
    android:id="@+id/loadingAnimation"
    android:layout_width="100dp"
    android:layout_height="100dp"
    app:lottie_rawRes="@raw/loading_cat"
    app:lottie_autoPlay="true"
    app:lottie_loop="true"
    android:visibility="gone" />
```

**En Kotlin:**
```kotlin
// Mostrar loading
binding.loadingAnimation.visibility = View.VISIBLE

// Ocultar loading
binding.loadingAnimation.visibility = View.GONE
```

---

## 🎯 Animaciones Lottie por Pantalla

### MainActivity (Pantalla Principal)
```
app/src/main/res/raw/
├── cat_animation.json          (Ícono del gato - DESCARGA DE LOTTIEFILES)
├── button_plus.json            (Botón + animado)
├── button_minus.json           (Botón - animado)
└── button_success.json         (Botón Guardar - checkmark)
```

### MenuActivity (Menú)
```
app/src/main/res/raw/
├── menu_expand.json            (Animación de expansión del menú)
├── menu_item_1.json            (Ícono de porciones)
├── menu_item_2.json            (Ícono de reloj)
├── menu_item_3.json            (Ícono de calendario)
└── menu_item_4.json            (Ícono de notificaciones)
```

### MealTimesActivity (Horarios)
```
app/src/main/res/raw/
├── clock_animation.json        (Reloj animado)
└── add_button.json             (Botón + flotante)
```

### WeeklyLogActivity (Registro Semanal)
```
app/src/main/res/raw/
├── calendar_animation.json     (Calendario animado)
└── empty_state.json            (Estado vacío - gato dormido)
```

---

## 📥 Links Directos a Animaciones Recomendadas

### Para el Ícono del Gato (Principal)
1. **Cute Cat Blinking** (Recomendado)
   - https://lottiefiles.com/animations/cute-cat-blink-NHOYfXAkkJ
   - Descarga y renombra a: `cat_animation.json`

2. **Cat Walking**
   - https://lottiefiles.com/animations/cat-walking-qYSNfSm9pv
   - Descarga y renombra a: `cat_animation.json`

3. **Cat Eating** (Perfecto para la app!)
   - https://lottiefiles.com/animations/cat-eating-HFwM2IcbsS
   - Descarga y renombra a: `cat_animation.json`

### Para Botones
1. **Button Click Animation**
   - https://lottiefiles.com/animations/button-click-3d-EVoG0QVlOH
   - Descarga y renombra a: `button_press.json`

2. **Success Checkmark**
   - https://lottiefiles.com/animations/success-checkmark-4Ubu5vqpJC
   - Descarga y renombra a: `button_success.json`

### Para Menú
1. **Menu Icon Animated**
   - https://lottiefiles.com/animations/hamburger-menu-pE0VGcYnxh
   - Descarga y renombra a: `menu_icon.json`

### Para Loading/Carga
1. **Cat Loading**
   - https://lottiefiles.com/animations/cat-loading-HLqtdIRqML
   - Descarga y renombra a: `loading_cat.json`

---

## 🚀 Pasos para Implementar

### Paso 1: Descargar Animaciones
```
1. Ve a cada link recomendado arriba
2. Clic en "Download"
3. Selecciona "Lottie JSON"
4. Descarga el archivo
```

### Paso 2: Instalar en el Proyecto
```
1. Abre la carpeta: app/src/main/res/raw/
2. Copia los archivos .json descargados
3. Renombra según la tabla de nombres arriba
4. Reemplaza los archivos existentes (placeholders)
```

### Paso 3: Sincronizar en Android Studio
```
File > Sync Project with Gradle Files
```

### Paso 4: Compilar y Ejecutar
```
Build > Clean Project
Build > Make Project
Run > Run 'app' (Shift + F10)
```

---

## 🎨 Personalizar Animaciones en Código

### Controlar Velocidad
```kotlin
binding.ivCatIcon.speed = 1.5f  // 1.5x más rápido
binding.ivCatIcon.speed = 0.5f  // 0.5x más lento
```

### Reproducir una Vez
```kotlin
binding.lottieButtonPress.apply {
    repeatCount = 0  // No repetir
    playAnimation()
}
```

### Reproducir desde Frame Específico
```kotlin
binding.ivCatIcon.setMinAndMaxFrame(0, 60)  // Solo frames 0-60
binding.ivCatIcon.playAnimation()
```

### Detectar Cuando Termina
```kotlin
binding.lottieButtonPress.addAnimatorListener(object : Animator.AnimatorListener {
    override fun onAnimationEnd(animation: Animator) {
        // Hacer algo cuando termina
        Toast.makeText(this@MainActivity, "Animación terminada", Toast.LENGTH_SHORT).show()
    }
    
    override fun onAnimationStart(animation: Animator) {}
    override fun onAnimationCancel(animation: Animator) {}
    override fun onAnimationRepeat(animation: Animator) {}
})
```

### Cambiar Animación Dinámicamente
```kotlin
// Cambiar entre animaciones
binding.ivCatIcon.setAnimation(R.raw.cat_eating)
binding.ivCatIcon.playAnimation()

// Después de 5 segundos
Handler(Looper.getMainLooper()).postDelayed({
    binding.ivCatIcon.setAnimation(R.raw.cat_sleeping)
    binding.ivCatIcon.playAnimation()
}, 5000)
```

---

## 🐛 Solución de Problemas

### Error: "Failed to find resource"
**Solución:**
```
1. Verifica que el archivo .json está en app/src/main/res/raw/
2. Verifica que el nombre no tiene espacios ni caracteres especiales
3. Sincroniza Gradle: File > Sync Project with Gradle Files
4. Clean Project: Build > Clean Project
```

### La animación no se muestra
**Solución:**
```kotlin
// Agregar fallback de imagen
app:lottie_fallbackRes="@mipmap/ic_launcher"

// O en código:
binding.ivCatIcon.setFallbackResource(R.mipmap.ic_launcher)
```

### La animación va muy rápido/lento
**Solución:**
```kotlin
binding.ivCatIcon.speed = 1.0f  // Ajustar velocidad (0.5 = lento, 2.0 = rápido)
```

### La app se crashea con Lottie
**Solución:**
```
1. Verifica que agregaste la dependencia en app/build.gradle
2. Sincroniza Gradle
3. Clean y Rebuild el proyecto
4. Verifica que el archivo JSON es válido (usa https://lottiefiles.com/validator)
```

---

## 📚 Recursos Adicionales

- **Documentación Lottie:** https://airbnb.io/lottie/#/android
- **LottieFiles:** https://lottiefiles.com/
- **Lottie Editor:** https://lottiefiles.com/editor
- **Lottie GitHub:** https://github.com/airbnb/lottie-android

---

## ✅ Checklist de Implementación

- [x] Dependencia Lottie agregada
- [x] Crash de MealTimesActivity corregido
- [x] Logo del gato ya generado en todos los tamaños
- [x] LottieAnimationView agregado en activity_main.xml
- [x] Archivos JSON placeholder creados en res/raw/
- [ ] Descargar animaciones reales de LottieFiles
- [ ] Reemplazar JSON placeholders con animaciones reales
- [ ] Sincronizar Gradle
- [ ] Compilar y probar

---

**🎉 ¡Sigue los pasos arriba para tener animaciones Lottie profesionales en toda tu app!**

*Última actualización: Octubre 2025*

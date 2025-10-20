# Guía para Subir AppGato a GitHub

## Preparación Previa

### 1. Crear Repositorio en GitHub

1. Ve a https://github.com
2. Inicia sesión en tu cuenta
3. Clic en el botón "+" en la esquina superior derecha
4. Selecciona "New repository"
5. Configura el repositorio:
   - **Repository name**: `AppGato`
   - **Description**: `Aplicación Android para registrar comidas de gatos 🐱`
   - **Visibilidad**: Elige Public o Private
   - **NO** marques "Initialize this repository with a README" (ya tenemos uno)
   - Clic en "Create repository"

### 2. Instalar Git (si no lo tienes)

Descarga e instala desde: https://git-scm.com/download/win

Verifica la instalación:
```powershell
git --version
```

### 3. Configurar Git (primera vez)

```powershell
git config --global user.name "Tu Nombre"
git config --global user.email "tu-email@ejemplo.com"
```

## Subir el Proyecto a GitHub

### Método 1: Línea de Comandos (PowerShell)

```powershell
# 1. Abrir PowerShell en la carpeta del proyecto
cd C:\Users\jqnfu\Desktop\Proyectos\AppGato

# 2. Inicializar repositorio Git
git init

# 3. Agregar todos los archivos
git add .

# 4. Verificar qué archivos se agregarán
git status

# 5. Hacer el primer commit
git commit -m "Initial commit: AppGato v1.0 - Aplicación de conteo de comidas para gatos"

# 6. Cambiar la rama a 'main' (si es necesario)
git branch -M main

# 7. Conectar con el repositorio remoto de GitHub
# REEMPLAZA 'TU_USUARIO' con tu nombre de usuario de GitHub
git remote add origin https://github.com/TU_USUARIO/AppGato.git

# 8. Subir los archivos a GitHub
git push -u origin main
```

### Método 2: GitHub Desktop (GUI)

1. **Descargar GitHub Desktop**
   - Ve a https://desktop.github.com/
   - Descarga e instala

2. **Agregar el repositorio**
   - Abre GitHub Desktop
   - File > Add Local Repository
   - Choose: `C:\Users\jqnfu\Desktop\Proyectos\AppGato`
   - Si dice "This directory does not appear to be a Git repository", clic en "create a repository"

3. **Hacer commit**
   - Escribe un mensaje de commit: "Initial commit: AppGato v1.0"
   - Clic en "Commit to main"

4. **Publicar a GitHub**
   - Clic en "Publish repository"
   - Marca o desmarca "Keep this code private" según prefieras
   - Clic en "Publish Repository"

### Método 3: Desde Android Studio

1. **Habilitar Git**
   - VCS > Enable Version Control Integration
   - Selecciona "Git"
   - Clic OK

2. **Agregar archivos**
   - VCS > Git > Add
   - Selecciona todos los archivos

3. **Commit**
   - VCS > Commit
   - Escribe mensaje: "Initial commit: AppGato v1.0"
   - Clic "Commit"

4. **Conectar con GitHub**
   - VCS > Git > Remotes
   - Clic en "+"
   - Name: origin
   - URL: https://github.com/TU_USUARIO/AppGato.git
   - Clic OK

5. **Push**
   - VCS > Git > Push
   - Clic "Push"

## Verificar que se Subió Correctamente

1. Ve a `https://github.com/TU_USUARIO/AppGato`
2. Deberías ver todos los archivos del proyecto
3. El README.md se mostrará automáticamente

## Actualizar el Repositorio (cambios futuros)

Después de hacer cambios en el código:

```powershell
# 1. Ver qué archivos cambiaron
git status

# 2. Agregar los cambios
git add .

# 3. Hacer commit
git commit -m "Descripción de los cambios"

# 4. Subir a GitHub
git push
```

## Comandos Git Útiles

### Ver historial de commits
```powershell
git log --oneline
```

### Ver diferencias
```powershell
# Diferencias no staged
git diff

# Diferencias staged
git diff --staged
```

### Deshacer cambios
```powershell
# Deshacer cambios en un archivo (antes de commit)
git checkout -- archivo.kt

# Deshacer último commit (mantiene cambios)
git reset --soft HEAD~1

# Deshacer último commit (borra cambios)
git reset --hard HEAD~1
```

### Crear ramas
```powershell
# Crear nueva rama
git branch nueva-funcionalidad

# Cambiar a la rama
git checkout nueva-funcionalidad

# O crear y cambiar en un solo comando
git checkout -b nueva-funcionalidad
```

### Fusionar ramas
```powershell
# Desde la rama main
git checkout main
git merge nueva-funcionalidad
```

## Buenas Prácticas

### 1. Mensajes de Commit Claros

Buenos ejemplos:
```
✅ "Add meal times notification feature"
✅ "Fix crash when deleting meal time"
✅ "Update app icon with cat logo"
✅ "Improve weekly log UI"
```

Malos ejemplos:
```
❌ "Fix"
❌ "Update"
❌ "Changes"
❌ "asdfasdf"
```

### 2. Commits Frecuentes

Haz commits pequeños y frecuentes en lugar de uno grande con muchos cambios.

### 3. Usar .gitignore

El archivo `.gitignore` ya está configurado para ignorar:
- Archivos de build
- Archivos de Android Studio (.idea, .iml)
- Archivos locales (local.properties)
- APKs generados

### 4. Branches para Funcionalidades

Para agregar nuevas funcionalidades:
```powershell
git checkout -b feature/multiple-cats
# Haces tus cambios
git commit -m "Add support for multiple cats"
git checkout main
git merge feature/multiple-cats
```

## Agregar Colaboradores

Si quieres que otros contribuyan:

1. Ve al repositorio en GitHub
2. Settings > Collaborators
3. Clic "Add people"
4. Ingresa su nombre de usuario o email

## Issues y Pull Requests

### Crear un Issue
1. Ve a la pestaña "Issues" en GitHub
2. Clic "New issue"
3. Describe el bug o mejora

### Crear un Pull Request
Útil si trabajas con ramas:
1. Push tu rama a GitHub
2. Ve al repositorio en GitHub
3. Clic "Compare & pull request"
4. Describe los cambios
5. Clic "Create pull request"

## README Badges (Opcional)

Agrega badges al inicio del README.md para que se vea más profesional:

```markdown
# AppGato 🐱

![Android](https://img.shields.io/badge/Android-7.0%2B-green)
![Kotlin](https://img.shields.io/badge/Kotlin-1.8.20-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Version](https://img.shields.io/badge/Version-1.0-red)
```

## Licencia

El proyecto ya incluye que es open source bajo MIT. Si quieres agregar un archivo LICENSE:

```powershell
# Crea archivo LICENSE
New-Item LICENSE -ItemType File
```

Luego copia el texto de la licencia MIT desde: https://opensource.org/licenses/MIT

## GitHub Pages (Opcional)

Si quieres crear una página web del proyecto:

1. Settings > Pages
2. Source: Deploy from a branch
3. Branch: main, folder: root
4. Save

## Releases

Para crear una versión release en GitHub:

1. Ve a la pestaña "Releases"
2. Clic "Create a new release"
3. Tag version: `v1.0`
4. Release title: `AppGato v1.0 - Initial Release`
5. Describe la versión
6. Adjunta el APK: `app-release.apk`
7. Clic "Publish release"

## Proteger la Rama Main

Para evitar commits directos a main:

1. Settings > Branches
2. Add rule
3. Branch name pattern: `main`
4. Marca "Require pull request reviews before merging"
5. Save changes

## GitHub Actions (CI/CD Avanzado)

Para compilar automáticamente cuando haces push:

Crea `.github/workflows/android.yml`:

```yaml
name: Android CI

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v2
    - name: Set up JDK 11
      uses: actions/setup-java@v2
      with:
        java-version: '11'
        distribution: 'adopt'
    - name: Grant execute permission for gradlew
      run: chmod +x gradlew
    - name: Build with Gradle
      run: ./gradlew build
```

## Solución de Problemas

### Error: "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/TU_USUARIO/AppGato.git
```

### Error: "failed to push some refs"
```powershell
# Primero hacer pull
git pull origin main --allow-unrelated-histories

# Luego push
git push origin main
```

### Cambiar URL del repositorio remoto
```powershell
git remote set-url origin https://github.com/NUEVO_USUARIO/AppGato.git
```

### Ver URL actual
```powershell
git remote -v
```

## Recursos Adicionales

- **Git Documentation**: https://git-scm.com/doc
- **GitHub Guides**: https://guides.github.com/
- **Git Cheat Sheet**: https://education.github.com/git-cheat-sheet-education.pdf

---

## 🎉 ¡Listo!

Ahora tu proyecto AppGato está en GitHub y otros pueden:
- ⭐ Darle estrella
- 🔄 Hacer fork
- 📥 Clonar el repositorio
- 🐛 Reportar issues
- 🚀 Contribuir con pull requests

**URL de tu repositorio será:**
`https://github.com/TU_USUARIO/AppGato`

---

*Última actualización: Octubre 2025*

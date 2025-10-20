"""
Script para eliminar archivos XML innecesarios del proyecto Android.
Limpia recursos y archivos por defecto que no se utilizan.
"""

import os
import shutil

# Archivos y carpetas a eliminar
FILES_TO_DELETE = [
    # Archivos de ejemplo/demo
    'app/src/androidTest/java/com/example/',
    'app/src/test/java/com/example/',
    
    # Layouts innecesarios (se conservan los que usamos)
    'app/src/main/res/layout/activity_first.xml',
    'app/src/main/res/layout/activity_second.xml',
    'app/src/main/res/layout/fragment_first.xml',
    'app/src/main/res/layout/fragment_second.xml',
    'app/src/main/res/layout/content_main.xml',
    
    # Archivos de ejemplo de navigation
    'app/src/main/res/navigation/',
    
    # Menús por defecto innecesarios
    'app/src/main/res/menu/menu_main.xml',
    
    # Drawables por defecto
    'app/src/main/res/drawable/ic_launcher_background.xml',
    'app/src/main/res/drawable-v24/',
    
    # Archivos de tema antiguos (conservamos themes.xml y colors.xml)
    'app/src/main/res/values/themes.xml.bak',
    'app/src/main/res/values-night/',  # Si no usas tema oscuro
]

# Archivos que DEBEN conservarse
KEEP_FILES = [
    'app/src/main/res/layout/activity_main.xml',
    'app/src/main/res/layout/activity_menu.xml',
    'app/src/main/res/layout/activity_portions_per_day.xml',
    'app/src/main/res/layout/activity_meal_times.xml',
    'app/src/main/res/layout/activity_weekly_log.xml',
    'app/src/main/res/layout/activity_notifications.xml',
    'app/src/main/res/layout/item_meal_time.xml',
    'app/src/main/res/layout/item_daily_log.xml',
    'app/src/main/res/values/themes.xml',
    'app/src/main/res/values/colors.xml',
    'app/src/main/res/values/strings.xml',
    'app/src/main/res/values/styles.xml',
]

def clean_project():
    """Elimina archivos innecesarios del proyecto"""
    print("="*60)
    print("🧹 LIMPIEZA DE ARCHIVOS INNECESARIOS - AppGato")
    print("="*60)
    print()
    
    script_dir = os.path.dirname(os.path.abspath(__file__))
    deleted_count = 0
    
    for file_path in FILES_TO_DELETE:
        full_path = os.path.join(script_dir, file_path)
        
        # Saltar si no existe
        if not os.path.exists(full_path):
            continue
        
        # Verificar que no esté en la lista de archivos a conservar
        if any(keep in file_path for keep in KEEP_FILES):
            print(f"⚠️  Conservando: {file_path}")
            continue
        
        try:
            # Eliminar archivo o carpeta
            if os.path.isfile(full_path):
                os.remove(full_path)
                print(f"✅ Eliminado archivo: {file_path}")
                deleted_count += 1
            elif os.path.isdir(full_path):
                shutil.rmtree(full_path)
                print(f"✅ Eliminada carpeta: {file_path}")
                deleted_count += 1
        except Exception as e:
            print(f"❌ Error al eliminar {file_path}: {e}")
    
    print()
    print("="*60)
    print(f"✨ Limpieza completada: {deleted_count} elementos eliminados")
    print("="*60)
    print()
    print("📋 Archivos conservados:")
    for keep_file in KEEP_FILES:
        if os.path.exists(os.path.join(script_dir, keep_file)):
            print(f"   ✓ {keep_file}")
    print()

if __name__ == "__main__":
    clean_project()

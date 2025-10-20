"""
Script para generar todos los tamaños de íconos de Android desde una imagen fuente.
Genera automáticamente los iconos para mipmap en todas las densidades.

Uso:
    python generate_icons.py ruta/a/logo.png

Requisitos:
    pip install Pillow
"""

from PIL import Image
import os
import sys

# Tamaños de iconos para cada densidad DPI
ICON_SIZES = {
    'mipmap-mdpi': 48,
    'mipmap-hdpi': 72,
    'mipmap-xhdpi': 96,
    'mipmap-xxhdpi': 144,
    'mipmap-xxxhdpi': 192
}

def create_rounded_icon(image, size):
    """Crea un ícono con esquinas redondeadas"""
    # Asegurar que la imagen es cuadrada
    image = image.resize((size, size), Image.Resampling.LANCZOS)
    
    # Crear máscara circular para el ícono redondo
    mask = Image.new('L', (size, size), 0)
    from PIL import ImageDraw
    draw = ImageDraw.Draw(mask)
    draw.ellipse((0, 0, size, size), fill=255)
    
    # Aplicar máscara circular
    output = Image.new('RGBA', (size, size), (0, 0, 0, 0))
    output.paste(image, (0, 0))
    output.putalpha(mask)
    
    return output

def generate_icons(source_image_path, output_base_dir):
    """
    Genera todos los tamaños de iconos necesarios para Android
    
    Args:
        source_image_path: Ruta de la imagen original del logo
        output_base_dir: Directorio base donde se guardarán los iconos
    """
    
    if not os.path.exists(source_image_path):
        print(f"❌ Error: No se encuentra la imagen: {source_image_path}")
        return False
    
    try:
        # Abrir imagen original
        print(f"📂 Abriendo imagen: {source_image_path}")
        original_image = Image.open(source_image_path)
        
        # Convertir a RGBA si no lo está
        if original_image.mode != 'RGBA':
            print("🔄 Convirtiendo imagen a RGBA...")
            original_image = original_image.convert('RGBA')
        
        # Generar iconos para cada densidad
        for folder, size in ICON_SIZES.items():
            # Crear carpeta si no existe
            output_dir = os.path.join(output_base_dir, folder)
            os.makedirs(output_dir, exist_ok=True)
            
            print(f"\n📐 Generando íconos para {folder} ({size}x{size}px)...")
            
            # Generar ícono normal
            icon = original_image.resize((size, size), Image.Resampling.LANCZOS)
            icon_path = os.path.join(output_dir, 'ic_launcher.png')
            icon.save(icon_path, 'PNG')
            print(f"   ✅ Guardado: {icon_path}")
            
            # Generar ícono redondo
            round_icon = create_rounded_icon(original_image, size)
            round_icon_path = os.path.join(output_dir, 'ic_launcher_round.png')
            round_icon.save(round_icon_path, 'PNG')
            print(f"   ✅ Guardado: {round_icon_path}")
        
        print("\n" + "="*60)
        print("✨ ¡Todos los íconos generados exitosamente!")
        print("="*60)
        return True
        
    except Exception as e:
        print(f"\n❌ Error al procesar la imagen: {e}")
        return False

def main():
    """Función principal"""
    print("="*60)
    print("🐱 GENERADOR DE ÍCONOS - AppGato")
    print("="*60)
    print()
    
    # Verificar argumentos
    if len(sys.argv) < 2:
        print("📋 Uso: python generate_icons.py <ruta_del_logo>")
        print()
        print("Ejemplo:")
        print("  python generate_icons.py logo_gato.png")
        print("  python generate_icons.py C:\\Users\\jqnfu\\Desktop\\logo.png")
        print()
        
        # Intentar buscar logo en el directorio actual
        possible_names = ['logo.png', 'logo_gato.png', 'cat_logo.png', 'icon.png', 'logo.jpg']
        found = False
        
        for name in possible_names:
            if os.path.exists(name):
                print(f"✅ Imagen encontrada: {name}")
                source_image = name
                found = True
                break
        
        if not found:
            print("❌ No se encontró ninguna imagen de logo.")
            print("   Por favor, especifica la ruta de la imagen.")
            sys.exit(1)
    else:
        source_image = sys.argv[1]
    
    # Directorio de salida (res del proyecto Android)
    script_dir = os.path.dirname(os.path.abspath(__file__))
    output_dir = os.path.join(script_dir, 'app', 'src', 'main', 'res')
    
    # Verificar que estamos en el directorio del proyecto
    if not os.path.exists(output_dir):
        print(f"⚠️  Advertencia: No se encuentra la carpeta res en: {output_dir}")
        print("    Creando estructura de carpetas...")
        os.makedirs(output_dir, exist_ok=True)
    
    print(f"📂 Directorio de salida: {output_dir}")
    print()
    
    # Generar iconos
    success = generate_icons(source_image, output_dir)
    
    if success:
        print()
        print("📝 Próximos pasos:")
        print("   1. Abre el proyecto en Android Studio")
        print("   2. Sincroniza Gradle (File > Sync Project with Gradle Files)")
        print("   3. Limpia el proyecto (Build > Clean Project)")
        print("   4. Compila y ejecuta la app")
        print()
        print("🎉 ¡Los íconos del gato ya están listos!")
    else:
        print()
        print("❌ Hubo un error al generar los íconos.")
        print("   Verifica que la imagen existe y es válida.")
        sys.exit(1)

if __name__ == "__main__":
    main()

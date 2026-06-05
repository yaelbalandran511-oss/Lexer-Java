# Lexer-Java
¿Qué hace este programa?
Lee un archivo con código y lo convierte en tokens (pedacitos que la computadora entiende).

Cómo usarlo (3 pasos)
Paso 1: Prepara tu archivo
Crea un archivo de texto con el código que quieres analizar.

Ejemplo: mi_codigo.txt

text
int x = 10 + 5;
float pi = 3.14;
if (x == 15) {
    return true;
}
Guárdalo dentro de la carpeta src/ de tu proyecto.

Paso 2: Configura IntelliJ (solo la primera vez)
Ve a Run → Edit Configurations

Haz clic en + → Application

Escribe en Program arguments: src/mi_codigo.txt

Haz clic en OK

Paso 3: Ejecuta
Presiona el botón Run (▶️) o presiona Shift + F10


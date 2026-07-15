"""
Clase: Expresiones Regulares (Regex)
Semillero de Programación

Este archivo contiene ejemplos prácticos de regex en Python.
Cada ejemplo está explicado con comentarios detallados.

Módulo principal: re
Documentación: https://docs.python.org/3/library/re.html
"""

import re


def ejemplo_1_buscar():
    """
    findall() — Buscar todas las coincidencias.

    Devuelve una lista con todas las subcadenas que coinciden.
    """
    print("=" * 60)
    print("EJEMPLO 1: Buscar todas las coincidencias (findall)")
    print("=" * 60)

    texto = "Contacto: admin@mail.com y soporte@empresa.co"

    # Patrón para buscar correos electrónicos.
    # \w+ → una o más letras, dígitos o guiones bajos.
    # @   → literal arroba.
    # \.  → punto literal (escapado con \).
    patron = r"\w+@\w+\.\w+"

    resultados = re.findall(patron, texto)

    for correo in resultados:
        print(f"  Encontrado: {correo}")

    print()


def ejemplo_2_validar():
    """
    fullmatch() — Validar que toda la cadena coincida con el patrón.

    Diferencia con match():
    - match() solo verifica desde el inicio.
    - fullmatch() verifica toda la cadena de inicio a fin.
    """
    print("=" * 60)
    print("EJEMPLO 2: Validar formato de fecha (fullmatch)")
    print("=" * 60)

    # Patrón para formato YYYY-MM-DD.
    # ^       → inicio de la cadena.
    # \d{4}   → exactamente 4 dígitos (año).
    # -       → guion literal.
    # \d{2}   → exactamente 2 dígitos (mes y día).
    # $       → fin de la cadena.
    patron = r"^\d{4}-\d{2}-\d{2}$"

    fechas = ["2026-07-15", "15/07/2026", "2026-1-5", "2026-12-31"]

    for fecha in fechas:
        if re.fullmatch(patron, fecha):
            print(f"  ✓ {fecha} es válida")
        else:
            print(f"  ✗ {fecha} no es válida")

    print()


def ejemplo_3_reemplazar():
    r"""
    sub() — Reemplazar coincidencias.

    Usa grupos de captura (\d{2}) para reorganizar partes del texto.
    En el reemplazo, \1, \2, \3 son los grupos capturados.
    """
    print("=" * 60)
    print("EJEMPLO 3: Reemplazar texto (sub)")
    print("=" * 60)

    texto = "Hoy es 15/07/2026, mañana es 16/07/2026"

    # Cambiar formato de DD/MM/YYYY a YYYY-MM-DD.
    # Grupo 1: (\d{2}) → día.
    # Grupo 2: (\d{2}) → mes.
    # Grupo 3: (\d{4}) → año.
    patron = r"(\d{2})/(\d{2})/(\d{4})"
    reemplazo = r"\3-\2-\1"

    resultado = re.sub(patron, reemplazo, texto)

    print(f"  Original:    {texto}")
    print(f"  Transformado: {resultado}")
    print()


def ejemplo_4_grupos():
    """
    search() con grupos — Extraer partes específicas de un texto.

    Grupos con nombre: (?P<nombre>...)
    Se acceden con match.group('nombre').
    """
    print("=" * 60)
    print("EJEMPLO 4: Extraer grupos con nombre (search)")
    print("=" * 60)

    log = "[2026-07-15 14:30:05] ERROR: conexión rechazada en puerto 8080"

    # Grupos con nombre para extraer cada parte del log.
    patron = r"\[(?P<fecha>[\d-]+)\s(?P<hora>[\d:]+)\]\s(?P<nivel>\w+):\s(?P<mensaje>.+)"

    match = re.search(patron, log)

    if match:
        print(f"  Fecha:   {match.group('fecha')}")
        print(f"  Hora:    {match.group('hora')}")
        print(f"  Nivel:   {match.group('nivel')}")
        print(f"  Mensaje: {match.group('mensaje')}")

    print()


def ejemplo_5_split():
    """
    split() — Dividir texto usando un patrón como separador.

    Más poderoso que str.split() porque acepta patrones.
    """
    print("=" * 60)
    print("EJEMPLO 5: Dividir texto (split)")
    print("=" * 60)

    texto = "manzana, naranja;  uva,  pera;banana"

    # Dividir por comas, punto y coma, o espacios (uno o más).
    # [,;\s]+ → uno o más separadores.
    frutas = re.split(r"[,;\s]+", texto)

    print(f"  Texto:  {texto}")
    print(f"  Lista:  {frutas}")
    print()


def ejemplo_6_compilar():
    """
    compile() — Compilar un patrón para reutilizarlo.

    Cuando vas a usar el mismo patrón muchas veces,
    compilarlo es más eficiente.
    """
    print("=" * 60)
    print("EJEMPLO 6: Compilar patrones (compile)")
    print("=" * 60)

    # Compilar una vez, usar muchas veces.
    # re.IGNORECASE → no distinguir mayúsculas/minúsculas.
    patron_email = re.compile(r"[\w.+-]+@[\w-]+\.[\w.]+", re.IGNORECASE)

    textos = [
        "Escríbeme a Juan@Mail.COM",
        "No hay correo aquí",
        "Contactos: a@b.co y x@y.org",
    ]

    for texto in textos:
        encontrados = patron_email.findall(texto)
        if encontrados:
            print(f"  En '{texto}':")
            for email in encontrados:
                print(f"    → {email}")
        else:
            print(f"  En '{texto}': sin coincidencias")

    print()


def ejemplo_7_flags():
    """
    Flags — Modificadores de comportamiento.

    re.IGNORECASE (re.I) → No distinguir mayúsculas/minúsculas.
    re.MULTILINE  (re.M) → ^ y $ funcionan por línea.
    re.DOTALL     (re.S) → El punto (.) también coincide con \n.
    re.VERBOSE    (re.X) → Permite comentarios dentro del patrón.
    """
    print("=" * 60)
    print("EJEMPLO 7: Flags y modo VERBOSE")
    print("=" * 60)

    # re.VERBOSE permite escribir la regex en múltiples líneas
    # con comentarios, haciéndola más legible.
    patron_url = re.compile(r"""
        https?://           # Protocolo (http o https).
        [\w\-.]             # Dominio (letras, guiones, puntos).
        +                   # Uno o más caracteres del dominio.
        (:\d+)?             # Puerto opcional (ej: :8080).
        (/[\w\-./?%&=]*)?   # Ruta opcional.
    """, re.VERBOSE)

    texto = "Visita https://ejemplo.com/pagina o http://api.local:3000/datos?id=5"

    for match in patron_url.finditer(texto):
        print(f"  URL encontrada: {match.group()}")

    print()


# =============================================================
# Ejecutar todos los ejemplos.
# =============================================================
if __name__ == "__main__":
    ejemplo_1_buscar()
    ejemplo_2_validar()
    ejemplo_3_reemplazar()
    ejemplo_4_grupos()
    ejemplo_5_split()
    ejemplo_6_compilar()
    ejemplo_7_flags()

    print("=" * 60)
    print("Herramienta recomendada: https://regex101.com")
    print("=" * 60)

# Semillero de Programación

Plantillas y soluciones para programación competitiva.

## Estructura del proyecto

```
semillero/
├── clases/
│   └── regex/
│       └── presentacion.html   # Clase interactiva de expresiones regulares
├── compentencia/
│   ├── presentacion.html       # Soluciones explicadas de nueve problemas UVA
│   └── soluciones/             # Implementaciones en Java y Python
├── java/
│   ├── Main.java                # Plantilla en Java con FastScanner
│   └── RegexEjemplos.java       # Ejemplos prácticos de regex en Java
├── python/
│   ├── main.py                  # Plantilla en Python con FastScanner
│   └── RegexEjemplos.py         # Ejemplos prácticos de regex en Python
└── README.md
```

## Plantillas

Cada plantilla incluye un **FastScanner** optimizado para leer entrada de forma rápida y un esqueleto de solución listo para usar.

### Caso soportado

- El problema **no indica cuántos casos** existen.
- Se debe leer hasta **EOF** (End Of File).

### Ejemplo incluido

Cada plantilla viene con un ejemplo de suma de dos números:

**Entrada:**
```
10 20
5 8
100 200
```

**Salida:**
```
30
13
300
```

## Uso

### Java

```bash
javac java/Main.java
echo "10 20" | java -cp java Main
```

### Python

```bash
echo "10 20" | python3 python/main.py
```

## Cómo usar las plantillas

1. Copie la plantilla del lenguaje que prefiera.
2. Modifique la sección **PROCESAR EL CASO** con la lógica del problema.
3. Ajuste la lectura de datos según la entrada del problema.
4. Guarde la respuesta en la sección **GUARDAR LA RESPUESTA**.

## Clases

### Expresiones regulares (regex)

`clases/regex/presentacion.html` es una clase interactiva para aprender expresiones regulares: metacaracteres, cuantificadores, clases predefinidas, grupos, patrones comunes, un probador en vivo y ejercicios con solución. Se abre directamente en el navegador, sin instalar nada:

```bash
open clases/regex/presentacion.html
```

Los ejemplos de código de esa clase también están disponibles como archivos ejecutables:

```bash
javac java/RegexEjemplos.java && java -cp java RegexEjemplos
python3 python/RegexEjemplos.py
```

### Ejercicios de competencia

`compentencia/presentacion.html` explica las ideas, algoritmos y complejidades de los nueve enunciados incluidos. Cada ejercicio tiene una solución ejecutable en Java y otra en Python dentro de `compentencia/soluciones/<número>/`.

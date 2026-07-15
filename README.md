# Semillero de Programación

Plantillas y soluciones para programación competitiva.

## Estructura del proyecto

```
semillero/
├── java/
│   └── Main.java        # Plantilla en Java con FastScanner
├── python/
│   └── main.py          # Plantilla en Python con FastScanner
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

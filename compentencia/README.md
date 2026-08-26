# Ejercicios de competencia

Esta carpeta reúne los nueve enunciados originales y sus soluciones para UVA / ICPC en Java y Python.

## Estructura

Cada problema tiene una carpeta independiente para que Java pueda conservar el nombre de clase que exige el juez:

```text
soluciones/<problema>/
├── java/Main.java
└── python/main.py
```

| Problema | Tema principal |
| --- | --- |
| 10058 — Jimmy's Riddles | Gramáticas y expresiones regulares |
| 10059 — The Hazard of CSE Department! | Geometría analítica |
| 1112 — Mice and Maze | Dijkstra sobre grafo invertido |
| 13298 — A Fibonacci Family Formula | Recurrencias lineales / Kitamasa |
| 336 — A Node Too Far | BFS con profundidad limitada |
| 343 — What Base Is This? | Sistemas de numeración |
| 401 — Palindromes | Cadenas y tabla de reflejos |
| 439 — Knight Moves | BFS sobre tablero |
| 440 — Eeny Meeny Moo | Josephus y simulación matemática |

## Ejecución

Desde la raíz del repositorio, reemplace `10058` por el número deseado.

```bash
python3 compentencia/soluciones/10058/python/main.py < entrada.txt

javac compentencia/soluciones/10058/java/Main.java
java -cp compentencia/soluciones/10058/java Main < entrada.txt
```

Abra `presentacion.html` en un navegador para consultar la explicación interactiva. Se navega con las flechas, la rueda del ratón, gestos táctiles o los controles en pantalla.

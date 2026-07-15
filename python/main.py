"""
Plantilla básica para programación competitiva en Python.

Caso típico:
- El problema no indica cuántos casos existen.
- La entrada contiene muchos casos.
- Se debe leer hasta EOF (End Of File).

Ejemplo de entrada:
10 20
5 8
100 200

Ejemplo de salida:
30
13
300

En este ejemplo, cada caso tiene dos números enteros y se imprime su suma.
Cambie la sección "PROCESAR EL CASO" según el problema.
"""

import sys


class FastScanner:
    """
    Lector rápido basado en sys.stdin.buffer.

    Lee toda la entrada de una sola vez y la separa en tokens.

    Permite leer:
    - palabras (strings);
    - enteros;
    - decimales (float);
    - datos hasta EOF.
    """

    def __init__(self):
        # Leer toda la entrada de golpe y separar por espacios en blanco.
        self.data = sys.stdin.buffer.read().split()

        # Posición actual dentro de la lista de tokens.
        self.index = 0

    def next(self):
        """
        Lee la siguiente palabra.

        :return: palabra leída o None si se alcanzó EOF.
        """
        if self.index >= len(self.data):
            return None

        value = self.data[self.index]
        self.index += 1
        return value.decode()

    def next_int(self):
        """
        Lee un número entero.

        :return: entero leído o None si se alcanzó EOF.
        """
        if self.index >= len(self.data):
            return None

        value = int(self.data[self.index])
        self.index += 1
        return value

    def next_float(self):
        """
        Lee un número decimal.

        :return: float leído o None si se alcanzó EOF.
        """
        if self.index >= len(self.data):
            return None

        value = float(self.data[self.index])
        self.index += 1
        return value


def solve():
    # Lector rápido para programación competitiva.
    scanner = FastScanner()

    while True:

        """
        Se intenta leer el primer número de cada caso.

        next_int() devuelve:
        - un número, si todavía quedan datos;
        - None, cuando se alcanza el final de la entrada.
        """
        a = scanner.next_int()

        if a is None:
            break

        """
        En este ejemplo, cada caso tiene dos números.

        Como el primer número ya fue leído, ahora se lee el segundo.
        """
        b = scanner.next_int()

        """
        Esta validación evita errores si la entrada termina
        con un caso incompleto.

        En una competencia, normalmente la entrada siempre es válida.
        """
        if b is None:
            break

        # =============================================================
        # PROCESAR EL CASO
        # =============================================================

        result = a + b

        # =============================================================
        # IMPRIMIR LA RESPUESTA
        # =============================================================

        print(result)


if __name__ == "__main__":
    solve()
import sys


class FastScanner:

    def __init__(self):
        self.data = sys.stdin.buffer.read().split()
        self.index = 0

    def next(self):
        if self.index >= len(self.data):
            return None

        value = self.data[self.index]
        self.index += 1
        return value.decode()

    def next_int(self):
        if self.index >= len(self.data):
            return None

        value = int(self.data[self.index])
        self.index += 1
        return value

    def next_float(self):
        if self.index >= len(self.data):
            return None

        value = float(self.data[self.index])
        self.index += 1
        return value


def solve():
    scanner = FastScanner()
    answers = []

    while True:
        # Leer el primer dato del caso.
        value = scanner.next_int()

        # Finalizar cuando no existan más datos.
        if value is None:
            break

        # Leer los demás datos del caso.
        # Procesar el problema.
        # Guardar la respuesta.

        answers.append(str(value))

    sys.stdout.write("\n".join(answers))


if __name__ == "__main__":
    solve()
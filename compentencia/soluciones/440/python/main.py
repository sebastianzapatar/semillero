import sys


def leaves_city_two_last(n: int, step: int) -> bool:
    # Tras eliminar la ciudad 1 quedan n-1 ciudades; la ciudad 2 ocupa el índice 0.
    # La recurrencia de Josephus calcula directamente el índice sobreviviente,
    # sin construir ni modificar una lista circular.
    survivor = 0
    for size in range(2, n):
        survivor = (survivor + step) % size
    return survivor == 0


def smallest_step(n: int) -> int:
    # Al probar desde 1, el primer valor válido es necesariamente el mínimo.
    step = 1
    while not leaves_city_two_last(n, step):
        step += 1
    return step


def main() -> None:
    answers = []
    for token in sys.stdin.buffer.read().split():
        n = int(token)
        if n == 0:
            break
        answers.append(str(smallest_step(n)))
    print("\n".join(answers))


if __name__ == "__main__":
    main()

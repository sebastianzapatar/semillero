import sys


def digit_value(char: str) -> int:
    """Convierte 0..9 y A..Z a los valores 0..35."""
    return ord(char) - ord("0") if char.isdigit() else ord(char) - ord("A") + 10


def minimum_base(number: str) -> int:
    # Toda cifra debe ser menor que la base; además el problema empieza en base 2.
    return max(2, max(map(digit_value, number)) + 1)


def main() -> None:
    output = []
    for line in sys.stdin:
        parts = line.split()
        if len(parts) != 2:
            continue
        x, y = parts
        # Asociamos cada valor posible de Y con la primera (menor) base que lo crea.
        bases_y: dict[int, int] = {}
        for base_y in range(minimum_base(y), 37):
            bases_y.setdefault(int(y, base_y), base_y)

        match = None
        # Las bases de X también se prueban en orden ascendente, así que el
        # primer encuentro respeta las bases mínimas solicitadas.
        for base_x in range(minimum_base(x), 37):
            value = int(x, base_x)
            if value in bases_y:
                match = (base_x, bases_y[value])
                break

        if match:
            output.append(f"{x} (base {match[0]}) = {y} (base {match[1]})")
        else:
            output.append(f"{x} is not equal to {y} in any base 2..36")
    print("\n".join(output))


if __name__ == "__main__":
    main()

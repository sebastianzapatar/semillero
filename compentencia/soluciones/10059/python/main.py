import math
import sys


EPS = 1e-10


def normalized(a: float, b: float, c: float) -> tuple[float, float, float]:
    """Normalize as x + by + c = 0, or ax + y + c = 0."""
    # El juez exige que el coeficiente de mayor valor absoluto sea exactamente 1.
    divisor = a if abs(a) >= abs(b) else b
    a, b, c = a / divisor, b / divisor, c / divisor
    # Evita salidas como -0.000 causadas por errores de punto flotante.
    values = [0.0 if abs(value) < 0.0005 else value for value in (a, b, c)]
    return values[0], values[1], values[2]


def direction_angle(line: tuple[float, float, float]) -> float:
    """Return the unoriented line angle in the interval [0, pi)."""
    a, b, _ = line
    # (-b, a) es un vector director de la recta ax + by + c = 0.
    angle = math.atan2(a, -b)
    if angle < 0:
        angle += math.pi
    if angle >= math.pi - EPS:
        angle -= math.pi
    return angle


def solve(p: int, q: int, r: int, s: int, t: int, u: int,
          d: int, e: int) -> list[tuple[float, float, float]]:
    norm1 = math.hypot(p, q)
    norm2 = math.hypot(s, t)

    # Si las normales son nulas no hay recta. Si el determinante vale cero,
    # AC y AE son paralelas y A está en el infinito. Las distancias indicadas
    # también pueden hacer que P deje de ser un punto único.
    if (norm1 < EPS or norm2 < EPS or abs(p * t - q * s) < EPS
            or d == 0 or e == 0 or d == e):
        return []

    # Por simetría, AP es uno de los dos bisectores. Ambos satisfacen
    # L1/||n1|| = ±L2/||n2||; cada signo produce una posible respuesta.
    lines = []
    for sign in (-1.0, 1.0):
        a = p / norm1 + sign * s / norm2
        b = q / norm1 + sign * t / norm2
        c = r / norm1 + sign * u / norm2
        if math.hypot(a, b) >= EPS:
            lines.append(normalized(a, b, c))

    # El enunciado pide imprimir las rectas por ángulo ascendente.
    lines.sort(key=direction_angle)
    return lines


def main() -> None:
    # La entrada solo contiene enteros; leerlos todos simplifica el formato.
    data = list(map(int, sys.stdin.buffer.read().split()))
    if not data:
        return
    cases, pos = data[0], 1
    out = []
    for _ in range(cases):
        p, q, r, s, t, u, d, e = data[pos:pos + 8]
        pos += 8
        lines = solve(p, q, r, s, t, u, d, e)
        if not lines:
            out.append("Equation not found.")
        else:
            out.extend(f"{a:.3f} {b:.3f} {c:.3f}" for a, b, c in lines)
    print("\n".join(out))


if __name__ == "__main__":
    main()

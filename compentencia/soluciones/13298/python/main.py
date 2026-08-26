import sys


MOD = 1_000_000_009


def combine(left: list[int], right: list[int], k: int) -> list[int]:
    """Multiply polynomials modulo x^k = x^(k-1) + ... + 1."""
    # Producto ordinario: antes de reducir puede tener grado 2k-2.
    product = [0] * (2 * k - 1)
    for i, a in enumerate(left):
        if a:
            for j, b in enumerate(right):
                product[i + j] = (product[i + j] + a * b) % MOD

    # La recurrencia permite reemplazar cada x^degree (degree >= k) por
    # x^(degree-1) + ... + x^(degree-k). Se reduce de mayor a menor grado.
    for degree in range(2 * k - 2, k - 1, -1):
        value = product[degree]
        if value:
            for offset in range(1, k + 1):
                product[degree - offset] = (product[degree - offset] + value) % MOD
    return product[:k]


def kth_fibonacci(k: int, n: int) -> int:
    """Obtiene f_n en O(k^2 log n) mediante el método de Kitamasa."""
    if n == 0 or k == 1:
        return 1

    # Para índices menores que k: f0=1, f1=1 y fi=2^(i-1).
    initial = [1]
    if k > 1:
        initial.append(1)
    for _ in range(2, k):
        initial.append(initial[-1] * 2 % MOD)

    # result representa 1 y base representa x. La exponenciación binaria
    # calculará x^n módulo el polinomio característico de la recurrencia.
    result = [1] + [0] * (k - 1)
    base = [0] * k
    base[1 if k > 1 else 0] = 1  # polinomio x

    exponent = n
    while exponent:
        if exponent & 1:
            result = combine(result, base, k)
        base = combine(base, base, k)
        exponent >>= 1

    # Los coeficientes obtenidos indican cómo combinar f0, ..., f(k-1).
    return sum(coef * value for coef, value in zip(result, initial)) % MOD


def main() -> None:
    values = list(map(int, sys.stdin.buffer.read().split()))
    out = []
    for pos in range(0, len(values), 2):
        k, n = values[pos], values[pos + 1]
        if k == 0 and n == 0:
            break
        out.append(str(kth_fibonacci(k, n)))
    print("\n".join(out))


if __name__ == "__main__":
    main()

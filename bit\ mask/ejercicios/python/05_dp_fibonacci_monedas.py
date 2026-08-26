"""
Programación Dinámica - Ejercicios Nivel Fácil/Medio
Fibonacci y Cambio de Monedas con Memoización y Tabulación
"""

# ============================================================================
# FIBONACCI - NIVEL FÁCIL
# ============================================================================

# 1. Fib sin DP (¡MUY LENTO!)
def fib_naive(n):
    """Recursión pura - O(2^n)"""
    if n <= 1:
        return n
    return fib_naive(n - 1) + fib_naive(n - 2)

# Prueba: fib_naive(35) tarda ~3 segundos


# 2. Fib con Memoización (TOP-DOWN)
def fib_memo(n, memo=None):
    """
    Guardar resultados para evitar recalcular
    Tiempo: O(n), Espacio: O(n)
    """
    if memo is None:
        memo = {}

    # Caso base
    if n <= 1:
        return n

    # ¿Ya lo calculé?
    if n in memo:
        return memo[n]

    # Calcular y guardar
    memo[n] = fib_memo(n - 1, memo) + fib_memo(n - 2, memo)
    return memo[n]


# 3. Fib con Tabulación (BOTTOM-UP)
def fib_tab(n):
    """
    Construir tabla desde casos base
    Tiempo: O(n), Espacio: O(n)
    """
    if n <= 1:
        return n

    # Crear tabla
    dp = [0] * (n + 1)
    dp[1] = 1

    # Llenar de abajo hacia arriba
    for i in range(2, n + 1):
        dp[i] = dp[i - 1] + dp[i - 2]

    return dp[n]


# 4. Fib Optimizado (espacio O(1))
def fib_optimized(n):
    """
    Solo necesito los últimos 2 valores
    Tiempo: O(n), Espacio: O(1)
    """
    if n <= 1:
        return n

    prev2, prev1 = 0, 1
    for _ in range(2, n + 1):
        curr = prev1 + prev2
        prev2 = prev1
        prev1 = curr

    return prev1


print("=" * 60)
print("FIBONACCI")
print("=" * 60)

print("\n✓ fib_memo(40) =", fib_memo(40))  # Instantáneo
print("✓ fib_tab(40) =", fib_tab(40))     # Instantáneo
print("✓ fib_optimized(40) =", fib_optimized(40))

# Comparación de velocidades
import time

n = 35
start = time.time()
result_memo = fib_memo(n)
time_memo = time.time() - start

start = time.time()
result_tab = fib_tab(n)
time_tab = time.time() - start

print(f"\nFib({n}):")
print(f"  Memoización: {result_memo} en {time_memo:.4f}s")
print(f"  Tabulación:  {result_tab} en {time_tab:.4f}s")


# ============================================================================
# CAMBIO DE MONEDAS - NIVEL MEDIANO
# ============================================================================

# Problema: Mínimo número de monedas para hacer cantidad X

# 1. Monedas con Memoización
def min_coins_memo(amount, coins, memo=None):
    """
    Mínimo # de monedas para hacer 'amount'
    Tiempo: O(amount × len(coins))
    Espacio: O(amount)
    """
    if memo is None:
        memo = {}

    # Caso base
    if amount == 0:
        return 0

    # ¿Ya calculé?
    if amount in memo:
        return memo[amount]

    # Inicializar con infinito
    min_result = float('inf')

    # Probar cada moneda
    for coin in coins:
        if coin <= amount:
            sub_result = min_coins_memo(amount - coin, coins, memo)
            if sub_result != float('inf'):
                min_result = min(min_result, 1 + sub_result)

    # Guardar
    memo[amount] = min_result
    return min_result


# 2. Monedas con Tabulación
def min_coins_tab(amount, coins):
    """
    Construir tabla de abajo hacia arriba
    Tiempo: O(amount × len(coins))
    Espacio: O(amount)
    """
    # Crear tabla con infinitos
    dp = [float('inf')] * (amount + 1)
    dp[0] = 0  # Para 0, necesito 0 monedas

    # Para cada cantidad
    for i in range(1, amount + 1):
        # Probar cada moneda
        for coin in coins:
            if coin <= i:
                dp[i] = min(dp[i], dp[i - coin] + 1)

    return dp[amount]


# 3. Monedas + RECONSTRUIR solución
def min_coins_with_path(amount, coins):
    """
    Retorna mínimo # monedas Y las monedas usadas
    """
    dp = [float('inf')] * (amount + 1)
    parent = [-1] * (amount + 1)  # Guardar qué moneda usamos
    dp[0] = 0

    for i in range(1, amount + 1):
        for coin in coins:
            if coin <= i and dp[i - coin] + 1 < dp[i]:
                dp[i] = dp[i - coin] + 1
                parent[i] = coin  # Guardamos esta moneda

    # Reconstruir camino
    if dp[amount] == float('inf'):
        return -1, []

    path = []
    curr = amount
    while curr > 0:
        coin_used = parent[curr]
        path.append(coin_used)
        curr -= coin_used

    return dp[amount], path


print("\n" + "=" * 60)
print("CAMBIO DE MONEDAS")
print("=" * 60)

coins = [1, 5, 10, 25]
amounts_to_test = [11, 27, 100]

print(f"\nMonedas disponibles: {coins}")

for amount in amounts_to_test:
    min_memo = min_coins_memo(amount, coins)
    min_tab = min_coins_tab(amount, coins)
    min_coins_num, coins_used = min_coins_with_path(amount, coins)

    print(f"\nPara ${amount}:")
    print(f"  Memoización: {min_memo} monedas")
    print(f"  Tabulación:  {min_tab} monedas")
    print(f"  Solución:    {coins_used} = {sum(coins_used)} (verificación)")
    print(f"  Conteo:      {min_coins_num} monedas")


# ============================================================================
# EJERCICIO: SUBCONJUNTO CON SUMA OBJETIVO - NIVEL MEDIANO
# ============================================================================

def can_make_sum(target, arr):
    """
    ¿Es posible hacer una suma exacta 'target' con elementos de arr?
    (Cada elemento se usa como máximo una vez)

    DP[i][s] = ¿es posible hacer suma s con primeros i elementos?
    Tiempo: O(n × target)
    Espacio: O(target)
    """
    n = len(arr)

    # dp[i][s] es True si podemos hacer suma s con primeros i elementos
    dp = [[False] * (target + 1) for _ in range(n + 1)]

    # Caso base: suma 0 siempre es posible (no tomar nada)
    for i in range(n + 1):
        dp[i][0] = True

    # Llenar tabla
    for i in range(1, n + 1):
        for s in range(target + 1):
            # Opción 1: no incluir arr[i-1]
            dp[i][s] = dp[i - 1][s]

            # Opción 2: incluir arr[i-1]
            if arr[i - 1] <= s:
                dp[i][s] = dp[i][s] or dp[i - 1][s - arr[i - 1]]

    return dp[n][target]


# Versión optimizada (espacio O(target))
def can_make_sum_optimized(target, arr):
    """
    Usar solo un array 1D en lugar de matriz 2D
    """
    dp = [False] * (target + 1)
    dp[0] = True

    for num in arr:
        # Recorrer de atrás hacia adelante para evitar usar el mismo
        # elemento dos veces
        for s in range(target, num - 1, -1):
            dp[s] = dp[s] or dp[s - num]

    return dp[target]


print("\n" + "=" * 60)
print("SUMA DE SUBCONJUNTO")
print("=" * 60)

test_cases = [
    ([3, 34, 4, 12, 5, 2], 9),   # True (4+5)
    ([3, 34, 4, 12, 5, 2], 30),  # False
    ([1, 5, 11, 5], 16),         # True (5+11)
    ([3, 3, 3, 3], 10),          # False (3+3+3=9, no 10)
]

for arr, target in test_cases:
    result1 = can_make_sum(target, arr)
    result2 = can_make_sum_optimized(target, arr)
    print(f"\narr={arr}, target={target}")
    print(f"  ¿Posible? {result1} (v1) / {result2} (v2 optimizada)")


# ============================================================================
# EJERCICIO: MONEDAS ILIMITADAS - NIVEL MEDIANO
# ============================================================================

def change_combinations(amount, coins):
    """
    ¿De cuántas FORMAS puedo hacer una cantidad?
    (Ahora cada moneda se puede usar ilimitadas veces)

    Diferencia con min_coins: Ahora queremos CONTAR formas, no minimizar

    Tiempo: O(amount × len(coins))
    Espacio: O(amount)
    """
    dp = [0] * (amount + 1)
    dp[0] = 1  # Una forma de hacer 0: no tomar nada

    # Para cada moneda
    for coin in coins:
        # Para cada cantidad
        for i in range(coin, amount + 1):
            # Sumar las formas de hacer (i - coin)
            dp[i] += dp[i - coin]

    return dp[amount]


print("\n" + "=" * 60)
print("FORMAS DE HACER CAMBIO (ILIMITADAS)")
print("=" * 60)

coins = [1, 2, 5]
print(f"\nMonedas: {coins}")

for amount in [5, 10, 15]:
    ways = change_combinations(amount, coins)
    print(f"${amount}: {ways} formas diferentes")

print("\nEjemplo para $5 con [1,2,5]:")
print("  [1,1,1,1,1]")
print("  [1,1,1,2]")
print("  [1,2,2]")
print("  [5]")
print("  Total: 4 formas ✓")


# ============================================================================
# RESUMEN Y BENCHMARKS
# ============================================================================

print("\n" + "=" * 60)
print("RESUMEN")
print("=" * 60)

print("""
MEMOIZACIÓN (Top-Down):
  + Natural: escribe como si fuera recursión pura
  + Eficiente: solo calcula lo necesario
  - Stack overflow posible
  - Overhead de llamadas

TABULACIÓN (Bottom-Up):
  + Más rápido: sin recursión
  + Control total: sabes qué se calcula
  - Menos natural: piensa "de abajo hacia arriba"
  - Puede calcular innecesarios

CUÁNDO USAR DP:
  ✓ Subproblemas superpuestos (fib, monedas)
  ✓ Subestructura óptima (mochila, LCS)
  ✓ Optimización o conteo
  ✗ Problemas greedy simples
  ✗ Sin subproblemas superpuestos
""")

print("\nEjercitación:")
print("  1. Fibonacci: Memoriza y tabufa")
print("  2. Monedas: Entiende el 'parent' para reconstruir")
print("  3. Suma subconjunto: Nota el recorrido hacia atrás")
print("  4. Cambio ilimitado: Compara con min_coins")

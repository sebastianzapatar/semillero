from collections import deque
import sys


MOVES = ((1, 2), (2, 1), (-1, 2), (-2, 1),
         (1, -2), (2, -1), (-1, -2), (-2, -1))


def position(square: str) -> tuple[int, int]:
    """Convierte una notación como a1 en coordenadas de 0 a 7."""
    return ord(square[0]) - ord("a"), int(square[1]) - 1


def shortest_path(origin: str, destination: str) -> int:
    # Cada casilla es un nodo y todos los movimientos cuestan uno: BFS devuelve
    # el mínimo número de saltos cuando visita el destino por primera vez.
    start, goal = position(origin), position(destination)
    queue = deque([(start[0], start[1], 0)])
    visited = {start}

    while queue:
        x, y, distance = queue.popleft()
        if (x, y) == goal:
            return distance
        for dx, dy in MOVES:
            nx, ny = x + dx, y + dy
            # Solo se encolan casillas dentro del tablero y aún no visitadas.
            if 0 <= nx < 8 and 0 <= ny < 8 and (nx, ny) not in visited:
                visited.add((nx, ny))
                queue.append((nx, ny, distance + 1))
    raise RuntimeError("Every chess square is reachable")


def main() -> None:
    output = []
    for line in sys.stdin:
        parts = line.split()
        if len(parts) != 2:
            continue
        origin, destination = parts
        moves = shortest_path(origin, destination)
        output.append(
            f"To get from {origin} to {destination} takes {moves} knight moves."
        )
    print("\n".join(output))


if __name__ == "__main__":
    main()

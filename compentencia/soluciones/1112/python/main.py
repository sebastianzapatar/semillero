import heapq
import sys


def dijkstra(graph: list[list[tuple[int, int]]], source: int) -> list[int]:
    """Calcula las distancias mínimas desde source con una cola de prioridad."""
    inf = 10**18
    distance = [inf] * len(graph)
    distance[source] = 0
    queue = [(0, source)]

    while queue:
        current_distance, node = heapq.heappop(queue)
        # Una celda puede entrar varias veces a la cola. Ignoramos versiones viejas.
        if current_distance != distance[node]:
            continue
        for neighbor, weight in graph[node]:
            candidate = current_distance + weight
            if candidate < distance[neighbor]:
                distance[neighbor] = candidate
                heapq.heappush(queue, (candidate, neighbor))
    return distance


def main() -> None:
    tokens = list(map(int, sys.stdin.buffer.read().split()))
    if not tokens:
        return
    cases, pos = tokens[0], 1
    answers = []

    for _ in range(cases):
        n, exit_cell, time_limit, connections = tokens[pos:pos + 4]
        pos += 4
        # Invertimos los arcos: llegar de a hasta la salida en el grafo original
        # equivale a llegar de la salida hasta a en este grafo.
        reversed_graph = [[] for _ in range(n)]
        for _ in range(connections):
            origin, destination, cost = tokens[pos:pos + 3]
            pos += 3
            reversed_graph[destination - 1].append((origin - 1, cost))

        # Un solo Dijkstra reemplaza una búsqueda independiente por cada ratón.
        distances = dijkstra(reversed_graph, exit_cell - 1)
        answers.append(str(sum(value <= time_limit for value in distances)))

    print("\n\n".join(answers))


if __name__ == "__main__":
    main()

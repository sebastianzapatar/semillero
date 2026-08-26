from collections import deque
import sys


def main() -> None:
    # Los identificadores no son consecutivos, por eso usamos un diccionario
    # en lugar de una lista indexada de 1 a N.
    data = list(map(int, sys.stdin.buffer.read().split()))
    pos = 0
    case_number = 1
    output = []

    while pos < len(data):
        connections = data[pos]
        pos += 1
        if connections == 0:
            break

        graph: dict[int, list[int]] = {}
        for _ in range(connections):
            a, b = data[pos], data[pos + 1]
            pos += 2
            graph.setdefault(a, []).append(b)
            graph.setdefault(b, []).append(a)

        while True:
            start, ttl = data[pos], data[pos + 1]
            pos += 2
            if start == 0 and ttl == 0:
                break

            # BFS recorre el grafo por capas; la capa es exactamente el TTL usado.
            distance = {start: 0}
            queue = deque([start])
            while queue:
                node = queue.popleft()
                # Un nodo a distancia TTL sí es alcanzable, pero ya no retransmite.
                if distance[node] == ttl:
                    continue
                for neighbor in graph.get(node, []):
                    if neighbor not in distance:
                        distance[neighbor] = distance[node] + 1
                        queue.append(neighbor)

            # Si start no pertenece a la red, quedó en distance pero no debe contarse.
            reachable = sum(node in graph for node in distance)
            missing = len(graph) - reachable
            output.append(
                f"Case {case_number}: {missing} nodes not reachable "
                f"from node {start} with TTL = {ttl}."
            )
            case_number += 1

    print("\n".join(output))


if __name__ == "__main__":
    main()

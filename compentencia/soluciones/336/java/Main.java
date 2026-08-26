import java.io.BufferedInputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();
        StringBuilder output = new StringBuilder();
        int caseNumber = 1;

        while (true) {
            int connections = scanner.nextInt();
            if (connections == 0) break;
            // Las etiquetas no son consecutivas: el mapa también permite contar
            // cuántos identificadores distintos pertenecen realmente a la red.
            Map<Integer, List<Integer>> graph = new HashMap<>();
            for (int i = 0; i < connections; i++) {
                int a = scanner.nextInt(), b = scanner.nextInt();
                graph.computeIfAbsent(a, ignored -> new ArrayList<>()).add(b);
                graph.computeIfAbsent(b, ignored -> new ArrayList<>()).add(a);
            }

            while (true) {
                int start = scanner.nextInt(), ttl = scanner.nextInt();
                if (start == 0 && ttl == 0) break;

                // BFS visita por capas; cada capa consume exactamente una unidad TTL.
                Map<Integer, Integer> distance = new HashMap<>();
                ArrayDeque<Integer> queue = new ArrayDeque<>();
                distance.put(start, 0);
                queue.add(start);
                while (!queue.isEmpty()) {
                    int node = queue.remove();
                    int currentDistance = distance.get(node);
                    // El nodo en la capa TTL es alcanzable, pero ya no retransmite.
                    if (currentDistance == ttl) continue;
                    for (int neighbor : graph.getOrDefault(node, Collections.emptyList())) {
                        if (!distance.containsKey(neighbor)) {
                            distance.put(neighbor, currentDistance + 1);
                            queue.add(neighbor);
                        }
                    }
                }

                // Si start no existe en el grafo, BFS lo incluye en distance, pero
                // no debe contarse como un nodo alcanzado de esta red.
                int reachable = 0;
                for (int node : distance.keySet()) if (graph.containsKey(node)) reachable++;
                int missing = graph.size() - reachable;
                output.append("Case ").append(caseNumber++).append(": ")
                      .append(missing).append(" nodes not reachable from node ")
                      .append(start).append(" with TTL = ").append(ttl).append(".\n");
            }
        }
        System.out.print(output);
    }

    private static final class FastScanner {
        // Lector por bytes porque conexiones y consultas pueden compartir línea.
        private final BufferedInputStream input = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int position, length;

        int nextInt() throws Exception {
            int character;
            do character = read(); while (character <= ' ');
            int value = 0;
            while (character > ' ') {
                value = value * 10 + character - '0';
                character = read();
            }
            return value;
        }

        private int read() throws Exception {
            if (position >= length) {
                length = input.read(buffer);
                position = 0;
                if (length < 0) return -1;
            }
            return buffer[position++];
        }
    }
}

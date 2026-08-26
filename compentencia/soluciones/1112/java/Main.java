import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Main {
    private static final class Edge {
        final int destination;
        final int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private static final class State implements Comparable<State> {
        final int node;
        final long distance;

        State(int node, long distance) {
            this.node = node;
            this.distance = distance;
        }

        public int compareTo(State other) {
            return Long.compare(distance, other.distance);
        }
    }

    private static long[] dijkstra(List<Edge>[] graph, int source) {
        // Distancias mínimas desde source en un grafo con pesos no negativos.
        long[] distance = new long[graph.length];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[source] = 0;
        PriorityQueue<State> queue = new PriorityQueue<>();
        queue.add(new State(source, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();
            // El mismo nodo puede entrar varias veces; descartamos estados antiguos.
            if (current.distance != distance[current.node]) continue;
            for (Edge edge : graph[current.node]) {
                long candidate = current.distance + edge.weight;
                if (candidate < distance[edge.destination]) {
                    distance[edge.destination] = candidate;
                    queue.add(new State(edge.destination, candidate));
                }
            }
        }
        return distance;
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();
        int cases = scanner.nextInt();
        StringBuilder output = new StringBuilder();
        for (int test = 0; test < cases; test++) {
            int n = scanner.nextInt();
            int exitCell = scanner.nextInt() - 1;
            int timeLimit = scanner.nextInt();
            int connections = scanner.nextInt();
            // En el grafo invertido, ir desde la salida hasta una celda equivale
            // a ir desde esa celda hasta la salida en el grafo original.
            List<Edge>[] reversedGraph = new List[n];
            for (int i = 0; i < n; i++) reversedGraph[i] = new ArrayList<>();

            for (int i = 0; i < connections; i++) {
                int origin = scanner.nextInt() - 1;
                int destination = scanner.nextInt() - 1;
                int cost = scanner.nextInt();
                reversedGraph[destination].add(new Edge(origin, cost));
            }

            // Así basta un Dijkstra en vez de ejecutar uno desde cada ratón.
            long[] distance = dijkstra(reversedGraph, exitCell);
            int mice = 0;
            for (long value : distance) if (value <= timeLimit) mice++;
            if (test > 0) output.append('\n');
            output.append(mice).append('\n');
        }
        System.out.print(output);
    }

    private static final class FastScanner {
        // Entrada rápida; las líneas vacías del formato no requieren trato especial.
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

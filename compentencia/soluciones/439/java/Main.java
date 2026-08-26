import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class Main {
    // Los ocho desplazamientos posibles de un caballo.
    private static final int[][] MOVES = {
        {1, 2}, {2, 1}, {-1, 2}, {-2, 1},
        {1, -2}, {2, -1}, {-1, -2}, {-2, -1}
    };

    private static int[] position(String square) {
        // Convierte, por ejemplo, a1 en (0, 0) y h8 en (7, 7).
        return new int[]{square.charAt(0) - 'a', square.charAt(1) - '1'};
    }

    private static int shortestPath(String origin, String destination) {
        // Cada movimiento cuesta uno; BFS encuentra el mínimo al visitar una
        // casilla por primera vez.
        int[] start = position(origin), goal = position(destination);
        int[][] distance = new int[8][8];
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) distance[x][y] = -1;
        }
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(start);
        distance[start[0]][start[1]] = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.remove();
            if (current[0] == goal[0] && current[1] == goal[1]) {
                return distance[current[0]][current[1]];
            }
            for (int[] move : MOVES) {
                int nx = current[0] + move[0], ny = current[1] + move[1];
                // Solo encolamos posiciones válidas y aún no visitadas.
                if (nx >= 0 && nx < 8 && ny >= 0 && ny < 8 && distance[nx][ny] < 0) {
                    distance[nx][ny] = distance[current[0]][current[1]] + 1;
                    queue.add(new int[]{nx, ny});
                }
            }
        }
        throw new IllegalStateException("Every chess square is reachable");
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 2) continue;
            int moves = shortestPath(parts[0], parts[1]);
            output.append("To get from ").append(parts[0]).append(" to ").append(parts[1])
                  .append(" takes ").append(moves).append(" knight moves.\n");
        }
        System.out.print(output);
    }
}

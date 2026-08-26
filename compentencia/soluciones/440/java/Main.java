import java.io.BufferedInputStream;

public class Main {
    private static boolean leavesCityTwoLast(int n, int step) {
        // Tras eliminar la ciudad 1 quedan n-1 ciudades; la ciudad 2 ocupa el índice 0.
        // La recurrencia de Josephus calcula el sobreviviente sin simular una
        // lista circular ni eliminar elementos físicamente.
        int survivor = 0;
        for (int size = 2; size < n; size++) survivor = (survivor + step) % size;
        return survivor == 0;
    }

    private static int smallestStep(int n) {
        // Probar desde 1 garantiza que el primer candidato válido sea el mínimo.
        int step = 1;
        while (!leavesCityTwoLast(n, step)) step++;
        return step;
    }

    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();
        StringBuilder output = new StringBuilder();
        while (true) {
            int n = scanner.nextInt();
            if (n == 0) break;
            output.append(smallestStep(n)).append('\n');
        }
        System.out.print(output);
    }

    private static final class FastScanner {
        // Entrada rápida para leer todos los valores hasta el cero terminador.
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

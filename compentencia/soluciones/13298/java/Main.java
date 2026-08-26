import java.io.BufferedInputStream;

public class Main {
    private static final long MOD = 1_000_000_009L;

    private static long[] combine(long[] left, long[] right, int k) {
        // Producto ordinario de dos polinomios de grado menor que k.
        long[] product = new long[2 * k - 1];
        for (int i = 0; i < k; i++) {
            if (left[i] == 0) continue;
            for (int j = 0; j < k; j++) {
                product[i + j] = (product[i + j] + left[i] * right[j]) % MOD;
            }
        }

        // La recurrencia da x^k = x^(k-1) + ... + x + 1. Reducimos desde
        // el mayor grado para que al terminar solo queden k coeficientes.
        for (int degree = 2 * k - 2; degree >= k; degree--) {
            long value = product[degree];
            if (value == 0) continue;
            for (int offset = 1; offset <= k; offset++) {
                product[degree - offset] = (product[degree - offset] + value) % MOD;
            }
        }

        long[] result = new long[k];
        System.arraycopy(product, 0, result, 0, k);
        return result;
    }

    private static long kthFibonacci(int k, long n) {
        // Kitamasa obtiene el término en O(k^2 log n), sin construir una matriz k*k.
        if (n == 0 || k == 1) return 1;

        // Para índices menores que k: f0=1, f1=1 y fi=2^(i-1).
        long[] initial = new long[k];
        initial[0] = 1;
        if (k > 1) initial[1] = 1;
        for (int i = 2; i < k; i++) initial[i] = initial[i - 1] * 2 % MOD;

        // result representa 1 y base representa x. La exponenciación binaria
        // calcula x^n módulo el polinomio característico.
        long[] result = new long[k];
        long[] base = new long[k];
        result[0] = 1;
        base[1] = 1; // polinomio x

        while (n > 0) {
            if ((n & 1) == 1) result = combine(result, base, k);
            base = combine(base, base, k);
            n >>= 1;
        }

        // Los coeficientes finales indican cómo combinar f0, ..., f(k-1).
        long answer = 0;
        for (int i = 0; i < k; i++) answer = (answer + result[i] * initial[i]) % MOD;
        return answer;
    }

    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner();
        StringBuilder output = new StringBuilder();
        while (true) {
            int k = scanner.nextInt();
            long n = scanner.nextLong();
            if (k == 0 && n == 0) break;
            output.append(kthFibonacci(k, n)).append('\n');
        }
        System.out.print(output);
    }

    private static final class FastScanner {
        // n llega a 10^15, por eso se lee y procesa como long.
        private final BufferedInputStream input = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int position, length;

        int nextInt() throws Exception { return (int) nextLong(); }

        long nextLong() throws Exception {
            int character;
            do character = read(); while (character <= ' ');
            long value = 0;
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

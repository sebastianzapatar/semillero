import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class Main {
    private static final double EPS = 1e-10;

    private static final class Line {
        double a, b, c;

        Line(double a, double b, double c) {
            // El juez exige que el coeficiente de mayor valor absoluto sea 1.
            double divisor = Math.abs(a) >= Math.abs(b) ? a : b;
            this.a = clean(a / divisor);
            this.b = clean(b / divisor);
            this.c = clean(c / divisor);
        }

        double directionAngle() {
            // (-b, a) es un vector director; una recta no orientada usa [0, pi).
            double angle = Math.atan2(a, -b);
            if (angle < 0) angle += Math.PI;
            if (angle >= Math.PI - EPS) angle -= Math.PI;
            return angle;
        }

        private static double clean(double value) {
            // Evita imprimir -0.000 por errores pequeños de punto flotante.
            return Math.abs(value) < 0.0005 ? 0.0 : value;
        }
    }

    private static List<Line> solve(int p, int q, int r, int s, int t, int u,
                                    int d, int e) {
        List<Line> answer = new ArrayList<>();
        double norm1 = Math.hypot(p, q);
        double norm2 = Math.hypot(s, t);

        // Normales nulas no definen rectas. Un determinante cero indica líneas
        // paralelas (A en el infinito). Las otras condiciones degeneran P.
        if (norm1 < EPS || norm2 < EPS || Math.abs((double) p * t - (double) q * s) < EPS
                || d == 0 || e == 0 || d == e) {
            return answer;
        }

        // Por simetría AP es un bisector. Sus dos ecuaciones cumplen
        // L1/||n1|| = +/- L2/||n2||.
        for (double sign : new double[]{-1.0, 1.0}) {
            double a = p / norm1 + sign * s / norm2;
            double b = q / norm1 + sign * t / norm2;
            double c = r / norm1 + sign * u / norm2;
            if (Math.hypot(a, b) >= EPS) {
                answer.add(new Line(a, b, c));
            }
        }
        // El formato exige las posibles rectas en orden angular ascendente.
        answer.sort(Comparator.comparingDouble(Line::directionAngle));
        return answer;
    }

    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        FastScanner scanner = new FastScanner();
        int cases = scanner.nextInt();
        StringBuilder output = new StringBuilder();
        for (int test = 0; test < cases; test++) {
            int p = scanner.nextInt(), q = scanner.nextInt(), r = scanner.nextInt();
            int s = scanner.nextInt(), t = scanner.nextInt(), u = scanner.nextInt();
            int d = scanner.nextInt(), e = scanner.nextInt();
            List<Line> lines = solve(p, q, r, s, t, u, d, e);
            if (lines.isEmpty()) {
                output.append("Equation not found.\n");
            } else {
                for (Line line : lines) {
                    output.append(String.format(Locale.US, "%.3f %.3f %.3f%n",
                            line.a, line.b, line.c));
                }
            }
        }
        System.out.print(output);
    }

    private static final class FastScanner {
        // Lector por bytes para evitar el costo de java.util.Scanner.
        private final BufferedInputStream input = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int position, length;

        int nextInt() throws Exception {
            int character;
            do character = read(); while (character <= ' ');
            int sign = 1;
            if (character == '-') {
                sign = -1;
                character = read();
            }
            int value = 0;
            while (character > ' ') {
                value = value * 10 + character - '0';
                character = read();
            }
            return value * sign;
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

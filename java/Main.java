import java.io.BufferedInputStream;
import java.io.IOException;

/**
 * Plantilla básica para programación competitiva.
 *
 * Caso típico:
 * - El problema no indica cuántos casos existen.
 * - La entrada contiene muchos casos.
 * - Se debe leer hasta EOF (End Of File).
 *
 * Ejemplo de entrada:
 * 10 20
 * 5 8
 * 100 200
 *
 * Ejemplo de salida:
 * 30
 * 13
 * 300
 *
 * En este ejemplo, cada caso tiene dos números enteros y se imprime su suma.
 * Cambie la sección "PROCESAR EL CASO" según el problema.
 */
public class Main {

    public static void main(String[] args) throws Exception {

        // Lector rápido para programación competitiva.
        FastScanner input = new FastScanner();

        // StringBuilder permite acumular toda la salida.
        // Es más eficiente que usar System.out.println muchas veces.
        StringBuilder output = new StringBuilder();

        /*
         * Se intenta leer el primer número de cada caso.
         *
         * nextLongOrNull() devuelve:
         * - un número, si todavía quedan datos;
         * - null, cuando se alcanza el final de la entrada.
         */
        Long a;

        while ((a = input.nextLongOrNull()) != null) {

            /*
             * En este ejemplo, cada caso tiene dos números.
             *
             * Como el primer número ya fue leído, ahora se lee el segundo.
             */
            Long b = input.nextLongOrNull();

            /*
             * Esta validación evita errores si la entrada termina
             * con un caso incompleto.
             *
             * En una competencia, normalmente la entrada siempre es válida.
             */
            if (b == null) {
                break;
            }

            // =========================================================
            // PROCESAR EL CASO
            // =========================================================

            long result = a + b;

            // =========================================================
            // GUARDAR LA RESPUESTA
            // =========================================================

            output.append(result).append('\n');
        }

        // Se imprime toda la salida de una sola vez.
        System.out.print(output);
    }

    /**
     * Lector rápido basado en BufferedInputStream.
     *
     * Permite leer:
     * - enteros;
     * - números long;
     * - palabras;
     * - datos hasta EOF.
     */
    static class FastScanner {

        private final BufferedInputStream input =
                new BufferedInputStream(System.in);

        // Buffer interno de 64 KB.
        private final byte[] buffer = new byte[1 << 16];

        // Posición actual dentro del buffer.
        private int pointer = 0;

        // Cantidad de bytes disponibles en el buffer.
        private int length = 0;

        /**
         * Lee un byte de la entrada.
         *
         * @return byte leído o -1 si se alcanzó EOF.
         */
        private int read() throws IOException {

            // Si ya se consumió el buffer, se vuelve a llenar.
            if (pointer >= length) {
                length = input.read(buffer);
                pointer = 0;

                // No quedan más datos.
                if (length == -1) {
                    return -1;
                }
            }

            return buffer[pointer++];
        }

        /**
         * Lee la siguiente palabra.
         *
         * @return palabra leída o null si se alcanzó EOF.
         */
        String next() throws IOException {
            StringBuilder token = new StringBuilder();

            int character;

            /*
             * Ignorar espacios, saltos de línea y tabulaciones
             * antes del siguiente dato.
             */
            do {
                character = read();

                if (character == -1) {
                    return null;
                }

            } while (character <= ' ');

            /*
             * Leer caracteres hasta encontrar un separador
             * o el final de la entrada.
             */
            while (character > ' ') {
                token.append((char) character);
                character = read();

                if (character == -1) {
                    break;
                }
            }

            return token.toString();
        }

        /**
         * Lee un número entero.
         *
         * @return Integer leído o null si se alcanzó EOF.
         */
        Integer nextIntOrNull() throws IOException {
            Long value = nextLongOrNull();

            if (value == null) {
                return null;
            }

            return value.intValue();
        }

        /**
         * Lee un número long.
         *
         * @return Long leído o null si se alcanzó EOF.
         */
        Long nextLongOrNull() throws IOException {

            int character;

            /*
             * Ignorar espacios, tabulaciones y saltos de línea.
             */
            do {
                character = read();

                if (character == -1) {
                    return null;
                }

            } while (character <= ' ');

            // Detectar números negativos.
            int sign = 1;

            if (character == '-') {
                sign = -1;
                character = read();
            }

            long value = 0;

            /*
             * Construir el número dígito por dígito.
             */
            while (character > ' ') {
                value = value * 10 + (character - '0');
                character = read();

                if (character == -1) {
                    break;
                }
            }

            return value * sign;
        }
    }
}

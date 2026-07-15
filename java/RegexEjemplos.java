import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Clase: Expresiones Regulares (Regex)
 * Semillero de Programación
 *
 * Este archivo contiene ejemplos prácticos de regex en Java.
 * Cada ejemplo está explicado con comentarios detallados.
 *
 * Clases principales: java.util.regex.Pattern, java.util.regex.Matcher
 *
 * NOTA IMPORTANTE:
 * En Java, las cadenas usan \ como escape. Por lo tanto,
 * para escribir \d en regex, se escribe "\\d" en el String.
 */
public class RegexEjemplos {

    public static void main(String[] args) {
        ejemplo1Buscar();
        ejemplo2Validar();
        ejemplo3Reemplazar();
        ejemplo4Grupos();
        ejemplo5Split();
        ejemplo6Compilar();
        ejemplo7Flags();

        System.out.println("=".repeat(60));
        System.out.println("Herramienta recomendada: https://regex101.com");
        System.out.println("=".repeat(60));
    }

    /**
     * Ejemplo 1: Buscar todas las coincidencias.
     *
     * Pattern.compile() compila la expresión regular.
     * matcher() crea un buscador sobre el texto.
     * find() avanza a la siguiente coincidencia.
     * group() devuelve el texto que coincidió.
     */
    static void ejemplo1Buscar() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 1: Buscar todas las coincidencias (find)");
        System.out.println("=".repeat(60));

        String texto = "Contacto: admin@mail.com y soporte@empresa.co";

        // Patrón para buscar correos electrónicos.
        // \\w+ → una o más letras, dígitos o guiones bajos.
        // @    → literal arroba.
        // \\.  → punto literal (doble escape en Java).
        Pattern patron = Pattern.compile("\\w+@\\w+\\.\\w+");
        Matcher buscador = patron.matcher(texto);

        while (buscador.find()) {
            System.out.println("  Encontrado: " + buscador.group());
        }

        System.out.println();
    }

    /**
     * Ejemplo 2: Validar que toda la cadena coincida.
     *
     * String.matches() verifica la cadena completa.
     * Equivale a usar ^ y $ automáticamente.
     */
    static void ejemplo2Validar() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 2: Validar formato de fecha (matches)");
        System.out.println("=".repeat(60));

        // Patrón para formato YYYY-MM-DD.
        // \\d{4} → exactamente 4 dígitos (año).
        // -      → guion literal.
        // \\d{2} → exactamente 2 dígitos (mes y día).
        String patron = "\\d{4}-\\d{2}-\\d{2}";

        String[] fechas = {"2026-07-15", "15/07/2026", "2026-1-5", "2026-12-31"};

        for (String fecha : fechas) {
            if (fecha.matches(patron)) {
                System.out.println("  ✓ " + fecha + " es válida");
            } else {
                System.out.println("  ✗ " + fecha + " no es válida");
            }
        }

        System.out.println();
    }

    /**
     * Ejemplo 3: Reemplazar coincidencias.
     *
     * String.replaceAll() reemplaza todas las coincidencias.
     * En el reemplazo, $1, $2, $3 son los grupos capturados.
     *
     * DIFERENCIA CON PYTHON:
     * - Python usa \1, \2, \3.
     * - Java usa $1, $2, $3.
     */
    static void ejemplo3Reemplazar() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 3: Reemplazar texto (replaceAll)");
        System.out.println("=".repeat(60));

        String texto = "Hoy es 15/07/2026, mañana es 16/07/2026";

        // Cambiar formato de DD/MM/YYYY a YYYY-MM-DD.
        // Grupo 1: (\\d{2}) → día.
        // Grupo 2: (\\d{2}) → mes.
        // Grupo 3: (\\d{4}) → año.
        String patron = "(\\d{2})/(\\d{2})/(\\d{4})";
        String reemplazo = "$3-$2-$1";

        String resultado = texto.replaceAll(patron, reemplazo);

        System.out.println("  Original:     " + texto);
        System.out.println("  Transformado: " + resultado);
        System.out.println();
    }

    /**
     * Ejemplo 4: Extraer grupos con nombre.
     *
     * Grupos con nombre: (?<nombre>...)
     * Se acceden con matcher.group("nombre").
     *
     * DIFERENCIA CON PYTHON:
     * - Python: (?P<nombre>...)
     * - Java:   (?<nombre>...)
     */
    static void ejemplo4Grupos() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 4: Extraer grupos con nombre (group)");
        System.out.println("=".repeat(60));

        String log = "[2026-07-15 14:30:05] ERROR: conexión rechazada en puerto 8080";

        // Grupos con nombre para extraer cada parte del log.
        String regex = "\\[(?<fecha>[\\d-]+)\\s(?<hora>[\\d:]+)\\]\\s(?<nivel>\\w+):\\s(?<mensaje>.+)";

        Matcher m = Pattern.compile(regex).matcher(log);

        if (m.find()) {
            System.out.println("  Fecha:   " + m.group("fecha"));
            System.out.println("  Hora:    " + m.group("hora"));
            System.out.println("  Nivel:   " + m.group("nivel"));
            System.out.println("  Mensaje: " + m.group("mensaje"));
        }

        System.out.println();
    }

    /**
     * Ejemplo 5: Dividir texto usando un patrón.
     *
     * String.split() acepta una regex como separador.
     * Más poderoso que separar por un solo carácter.
     */
    static void ejemplo5Split() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 5: Dividir texto (split)");
        System.out.println("=".repeat(60));

        String texto = "manzana, naranja;  uva,  pera;banana";

        // Dividir por comas, punto y coma, o espacios.
        // [,;\\s]+ → uno o más separadores.
        String[] frutas = texto.split("[,;\\s]+");

        System.out.println("  Texto: " + texto);
        System.out.print("  Lista: [");
        for (int i = 0; i < frutas.length; i++) {
            System.out.print(frutas[i]);
            if (i < frutas.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println();
    }

    /**
     * Ejemplo 6: Compilar patrones para reutilizarlos.
     *
     * Pattern.compile() compila una vez.
     * El objeto Pattern se puede reutilizar muchas veces.
     *
     * CASE_INSENSITIVE → no distinguir mayúsculas/minúsculas.
     */
    static void ejemplo6Compilar() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 6: Compilar patrones (Pattern.compile)");
        System.out.println("=".repeat(60));

        // Compilar una vez, usar muchas veces.
        Pattern patronEmail = Pattern.compile(
                "[\\w.+-]+@[\\w-]+\\.[\\w.]+",
                Pattern.CASE_INSENSITIVE
        );

        String[] textos = {
                "Escríbeme a Juan@Mail.COM",
                "No hay correo aquí",
                "Contactos: a@b.co y x@y.org",
        };

        for (String texto : textos) {
            Matcher m = patronEmail.matcher(texto);
            boolean encontro = false;

            while (m.find()) {
                if (!encontro) {
                    System.out.println("  En '" + texto + "':");
                    encontro = true;
                }
                System.out.println("    → " + m.group());
            }

            if (!encontro) {
                System.out.println("  En '" + texto + "': sin coincidencias");
            }
        }

        System.out.println();
    }

    /**
     * Ejemplo 7: Flags de comportamiento.
     *
     * Pattern.CASE_INSENSITIVE → No distinguir mayúsculas/minúsculas.
     * Pattern.MULTILINE        → ^ y $ funcionan por línea.
     * Pattern.DOTALL            → El punto (.) coincide con \n.
     * Pattern.COMMENTS          → Permite comentarios (modo VERBOSE).
     *
     * Se pueden combinar con | (OR bit a bit).
     */
    static void ejemplo7Flags() {
        System.out.println("=".repeat(60));
        System.out.println("EJEMPLO 7: Flags de comportamiento");
        System.out.println("=".repeat(60));

        // Pattern.COMMENTS permite comentarios con # en la regex.
        // Equivale a re.VERBOSE en Python.
        Pattern patronUrl = Pattern.compile(
                "https?://     # Protocolo (http o https)\n" +
                "[\\w\\-.]     # Dominio\n" +
                "+             # Uno o más caracteres del dominio\n" +
                "(:\\d+)?      # Puerto opcional\n" +
                "(/[\\w\\-./?%&=]*)?  # Ruta opcional\n",
                Pattern.COMMENTS
        );

        String texto = "Visita https://ejemplo.com/pagina o http://api.local:3000/datos?id=5";

        Matcher m = patronUrl.matcher(texto);

        while (m.find()) {
            System.out.println("  URL encontrada: " + m.group());
        }

        System.out.println();
    }
}

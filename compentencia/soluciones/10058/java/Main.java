import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

public class Main {
    // La gramática es regular: las producciones recursivas únicamente representan
    // listas. Construimos la expresión desde NOUN hasta STATEMENT para conservar
    // una correspondencia directa con las reglas del enunciado.
    private static final String NOUN = "(?:tom|jerry|goofy|mickey|jimmy|dog|cat|mouse)";
    private static final String ACTOR = "(?:(?:a|the) )?" + NOUN;
    private static final String ACTIVE_LIST = ACTOR + "(?: and " + ACTOR + ")*";
    private static final String VERB = "(?:hate|love|know|like)s?";
    private static final String ACTION = ACTIVE_LIST + " " + VERB + " " + ACTIVE_LIST;
    // matcher.matches() exige que toda la línea, y no solo una parte, sea válida.
    private static final Pattern STATEMENT = Pattern.compile(ACTION + "(?:, " + ACTION + ")*");

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        String line;
        // Cada línea es un caso independiente; se procesa hasta EOF.
        while ((line = reader.readLine()) != null) {
            output.append(STATEMENT.matcher(line).matches() ? "YES I WILL" : "NO I WON'T")
                  .append('\n');
        }
        System.out.print(output);
    }
}

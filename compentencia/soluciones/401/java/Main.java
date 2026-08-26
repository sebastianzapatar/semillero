import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {
    private static final Map<Character, Character> MIRROR = new HashMap<>();

    static {
        // Cada posición relaciona un carácter válido con su reflejo. Los símbolos
        // que no aparecen aquí no poseen una imagen especular válida.
        String characters = "AEHIJLMOSTUVWXYZ12358";
        String reverses = "A3HILJMO2TUVWXY51SEZ8";
        for (int i = 0; i < characters.length(); i++) {
            MIRROR.put(characters.charAt(i), reverses.charAt(i));
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        String word;
        while ((word = reader.readLine()) != null) {
            // Las dos propiedades se calculan de forma independiente en una pasada.
            boolean palindrome = true;
            boolean mirrored = true;
            for (int i = 0, j = word.length() - 1; i <= j; i++, j--) {
                if (word.charAt(i) != word.charAt(j)) palindrome = false;
                if (MIRROR.getOrDefault(word.charAt(j), ' ') != word.charAt(i)) mirrored = false;
            }

            String description;
            if (palindrome && mirrored) description = "is a mirrored palindrome.";
            else if (palindrome) description = "is a regular palindrome.";
            else if (mirrored) description = "is a mirrored string.";
            else description = "is not a palindrome.";
            // El juez exige una línea vacía después de cada clasificación.
            output.append(word).append(" -- ").append(description).append("\n\n");
        }
        System.out.print(output);
    }
}

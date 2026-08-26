import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class Main {
    private static int digitValue(char character) {
        // Convierte 0..9 y A..Z en valores numéricos de 0 a 35.
        return Character.isDigit(character) ? character - '0' : character - 'A' + 10;
    }

    private static int minimumBase(String number) {
        // Toda cifra debe ser menor que la base; la base mínima permitida es 2.
        int largest = 0;
        for (int i = 0; i < number.length(); i++) {
            largest = Math.max(largest, digitValue(number.charAt(i)));
        }
        return Math.max(2, largest + 1);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 2) continue;
            String x = parts[0], y = parts[1];

            // Guardamos cada posible valor de Y con la menor base que lo produce.
            // BigInteger evita cualquier desbordamiento durante la conversión.
            Map<BigInteger, Integer> basesY = new HashMap<>();
            for (int base = minimumBase(y); base <= 36; base++) {
                basesY.putIfAbsent(new BigInteger(y, base), base);
            }

            int answerX = -1, answerY = -1;
            // Al probar X en orden, el primer encuentro usa también su menor base.
            for (int base = minimumBase(x); base <= 36; base++) {
                Integer matchingBase = basesY.get(new BigInteger(x, base));
                if (matchingBase != null) {
                    answerX = base;
                    answerY = matchingBase;
                    break;
                }
            }

            if (answerX >= 0) {
                output.append(x).append(" (base ").append(answerX).append(") = ")
                      .append(y).append(" (base ").append(answerY).append(")\n");
            } else {
                output.append(x).append(" is not equal to ").append(y)
                      .append(" in any base 2..36\n");
            }
        }
        System.out.print(output);
    }
}

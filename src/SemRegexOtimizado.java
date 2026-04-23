import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.stream.Stream;

public class SemRegexOtimizado {

    private static final int TAMANHO_CNPJ = 14;

    public static boolean isValid(String input) {
        if (input == null) return false;

        char[] c = new char[TAMANHO_CNPJ];
        int j = 0;

        // extração + validação + early exit
        for (int i = 0; i < input.length() && j < TAMANHO_CNPJ; i++) {
            char ch = input.charAt(i);

            if ((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'Z')) {
                c[j++] = ch;
            }
        }

        if (j != TAMANHO_CNPJ) return false;

        // todos zeros check inline (sem loop separado)
        boolean allZero = true;
        for (int i = 0; i < TAMANHO_CNPJ; i++) {
            if (c[i] != '0') {
                allZero = false;
                break;
            }
        }
        if (allZero) return false;

        // cálculo direto DV1 (loop unrolled)
        int s =
            (c[0]-'0') * 5 +
            (c[1]-'0') * 4 +
            (c[2]-'0') * 3 +
            (c[3]-'0') * 2 +
            (c[4]-'0') * 9 +
            (c[5]-'0') * 8 +
            (c[6]-'0') * 7 +
            (c[7]-'0') * 6 +
            (c[8]-'0') * 5 +
            (c[9]-'0') * 4 +
            (c[10]-'0') * 3 +
            (c[11]-'0') * 2;

        int r = s - 11 * (s / 11);
        int dv1 = (r < 2) ? 0 : 11 - r;

        // cálculo direto DV2
        s =
            (c[0]-'0') * 6 +
            (c[1]-'0') * 5 +
            (c[2]-'0') * 4 +
            (c[3]-'0') * 3 +
            (c[4]-'0') * 2 +
            (c[5]-'0') * 9 +
            (c[6]-'0') * 8 +
            (c[7]-'0') * 7 +
            (c[8]-'0') * 6 +
            (c[9]-'0') * 5 +
            (c[10]-'0') * 4 +
            (c[11]-'0') * 3 +
            dv1 * 2;

        r = s - 11 * (s / 11);
        int dv2 = (r < 2) ? 0 : 11 - r;

        return dv1 == (c[12] - '0') &&
               dv2 == (c[13] - '0');
    }

    void main(String[] args) throws IOException {
        var file = args.length > 0 ? args[0] : "data.txt";
        var entries = new HashMap<String, Boolean>();

        long start = System.nanoTime();

        try (Stream<String> stream = Files.lines(Paths.get(file))) {
            stream.forEach(item -> entries.put(item, isValid(item)));
        }

        long end = System.nanoTime();

        IO.println("Tempo de execução: " + (end - start) / 1_000_000.0 + " ms, itens mapeados: " + entries.size());
    }
}
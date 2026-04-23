import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.stream.Stream;

public class All {
    void main(String[] args) throws IOException {
        var file = args.length > 0 ? args[0] : "data.txt";

        long start = System.nanoTime();

        try (Stream<String> stream = Files.lines(Paths.get(file))) {
            stream.forEach(item -> {
                var isValid = (SemCompilar.isValid(item) == ComCompilar.isValid(item) == SemRegex.isValid(item) == SemRegexOtimizado.isValid(item));
                if (!isValid) {
                    IO.println("CNPJ inválido: " + item);
                    IO.println("SemCompilar: " + SemCompilar.isValid(item));
                    IO.println("ComCompilar: " + ComCompilar.isValid(item));
                    IO.println("SemRegex: " + SemRegex.isValid(item));
                    IO.println("SemRegexOtimizado: " + SemRegexOtimizado.isValid(item));
                    IO.println("--------------------------------------------------");
                }
            });
        }

        long end = System.nanoTime();

        IO.println("Tempo de execução: " + (end - start) / 1_000_000.0 + " ms");
    }
}

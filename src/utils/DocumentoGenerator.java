import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

private static final Random RANDOM = new Random();
private static final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

public static String gerarDocumentoValido() {
  return RANDOM.nextBoolean() ? gerarCpfValido() : gerarCnpjValido();
}

public static String gerarDocumentoInvalido() {
  return RANDOM.nextBoolean() ? gerarCpfInvalido() : gerarCnpjInvalido();
}

// ========================
// CPF
// ========================

public static String gerarCpfValido() {
  String cpf = gerarNumerico(11);

  // 50% chance com máscara
  if (RANDOM.nextBoolean()) {
    return aplicarMascaraCpf(cpf);
  }
  return cpf;
}

public static String gerarCpfInvalido() {
  return switch (RANDOM.nextInt(4)) {
    case 0 -> gerarNumerico(10); // tamanho errado
    case 1 -> gerarAlfanumerico(11); // contém letras
    case 2 -> aplicarMascaraCpf(gerarNumerico(11)).replace(".", ""); // máscara quebrada
    default -> "123.456.78-900"; // separadores em posições inválidas
  };
}

// ========================
// CNPJ
// ========================

public static String gerarCnpjValido() {
  String base = gerarAlfanumerico(12) + gerarNumerico(2);

  // 50% chance com máscara
  if (RANDOM.nextBoolean()) {
    return aplicarMascaraCnpj(base);
  }
  return base;
}

public static String gerarCnpjInvalido() {
  return switch (RANDOM.nextInt(4)) {
    case 0 -> gerarAlfanumerico(14); // últimos 2 não numéricos
    case 1 -> gerarAlfanumerico(10) + gerarNumerico(2); // tamanho errado
    case 2 -> aplicarMascaraCnpj(gerarAlfanumerico(12) + gerarNumerico(2))
      .replace("/", ""); // máscara quebrada
    default -> "12.3456.78/0001-95"; // separadores fora do padrão
  };
}

// ========================
// MÁSCARAS
// ========================

private static String aplicarMascaraCpf(String cpf) {
  // 000.000.000-00
  return cpf.substring(0, 3) + "." +
    cpf.substring(3, 6) + "." +
    cpf.substring(6, 9) + "-" +
    cpf.substring(9, 11);
}

private static String aplicarMascaraCnpj(String cnpj) {
  // 00.000.000/0000-00
  return cnpj.substring(0, 2) + "." +
    cnpj.substring(2, 5) + "." +
    cnpj.substring(5, 8) + "/" +
    cnpj.substring(8, 12) + "-" +
    cnpj.substring(12, 14);
}

// ========================
// HELPERS
// ========================

private static String gerarNumerico(int tamanho) {
  StringBuilder sb = new StringBuilder();
  for (int i = 0; i < tamanho; i++) {
    sb.append(RANDOM.nextInt(10));
  }
  return sb.toString();
}

private static String gerarAlfanumerico(int tamanho) {
  StringBuilder sb = new StringBuilder();
  for (int i = 0; i < tamanho; i++) {
    sb.append(ALPHANUM.charAt(RANDOM.nextInt(ALPHANUM.length())));
  }
  return sb.toString();
}

void main(String[] args) {
  var TOTAL = Objects.nonNull(args[0]) ? Integer.parseInt(args[0]) : 1;
  Set<String> entries = new HashSet<>();
  for (int i = 0; entries.size() < TOTAL; i++) {
    Random rand = new Random();
    if(rand.nextBoolean()) {
      entries.add(gerarDocumentoValido());
    } else {
      entries.add(gerarDocumentoInvalido());
    }
  }
  entries.forEach(IO::println);
}

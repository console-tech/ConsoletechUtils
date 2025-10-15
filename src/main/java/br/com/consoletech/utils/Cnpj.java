package br.com.consoletech.utils;

public record Cnpj(String value) {

    public Cnpj {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CNPJ não pode ser nulo ou vazio.");
        }

        // Remove tudo que não for número
        value = value.replaceAll("\\D", "");

        if (value.length() != 14) {
            throw new IllegalArgumentException("CNPJ deve ter 14 dígitos.");
        }

        if (!isValidCnpj(value)) {
            throw new IllegalArgumentException("CNPJ inválido.");
        }
    }

    private static boolean isValidCnpj(String cnpj) {
        if (cnpj.matches("(\\d)\\1{13}")) return false;

        try {
            int[] pesos1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
            int[] pesos2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

            int soma1 = 0, soma2 = 0;

            for (int i = 0; i < 12; i++) {
                int digito = cnpj.charAt(i) - '0';
                soma1 += digito * pesos1[i];
                soma2 += digito * pesos2[i];
            }

            int digito1 = soma1 % 11;
            digito1 = (digito1 < 2) ? 0 : 11 - digito1;
            soma2 += digito1 * pesos2[12];

            int digito2 = soma2 % 11;
            digito2 = (digito2 < 2) ? 0 : 11 - digito2;

            return digito1 == (cnpj.charAt(12) - '0') &&
                   digito2 == (cnpj.charAt(13) - '0');
        } catch (Exception e) {
            return false;
        }
    }

    public String format() {
        return String.format("%s.%s.%s/%s-%s",
                value.substring(0, 2),
                value.substring(2, 5),
                value.substring(5, 8),
                value.substring(8, 12),
                value.substring(12, 14));
    }

    @Override
    public String toString() {
        return value;
    }
}

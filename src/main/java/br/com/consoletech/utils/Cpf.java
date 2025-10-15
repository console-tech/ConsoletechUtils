package br.com.consoletech.utils;

public record Cpf( String value ) {

    public Cpf {

        if ( value == null || value.isBlank() ) {
            throw new IllegalArgumentException("CPF não pode ser nulo ou vazio.");
        }

        // Remove caracteres que não são números
        value = value.replaceAll("\\D", "");

        if ( value.length() != 11 ) {
            throw new IllegalArgumentException("CPF deve ter 11 dígitos.");
        }

        if ( !isValidCpf( value ) ) {
            throw new IllegalArgumentException("CPF inválido.");
        }

    }

    private static boolean isValidCpf( String cpf ) {
        if (cpf.matches("(\\d)\\1{10}")) return false;

        try {
            int d1 = 0, d2 = 0;
            for (int i = 0; i < 9; i++) {
                int digito = cpf.charAt(i) - '0';
                d1 += (10 - i) * digito;
                d2 += (11 - i) * digito;
            }

            d1 = (d1 * 10) % 11;
            if (d1 == 10) d1 = 0;
            d2 += 2 * d1;
            d2 = (d2 * 10) % 11;
            if (d2 == 10) d2 = 0;

            return d1 == cpf.charAt(9) - '0' && d2 == cpf.charAt(10) - '0';
        } catch ( Exception e ) {
            return false;
        }
    }

    public String format() {
        return String.format("%s.%s.%s-%s",
                value.substring(0, 3),
                value.substring(3, 6),
                value.substring(6, 9),
                value.substring(9, 11));
    }

    @Override
    public String toString() {
        return value;
    }
}

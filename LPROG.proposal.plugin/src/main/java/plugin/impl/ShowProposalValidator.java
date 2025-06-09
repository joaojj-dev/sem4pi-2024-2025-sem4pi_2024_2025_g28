package plugin.impl;

import java.util.Map;

public class ShowProposalValidator {
    public static void validate(Map<String, String> data) {
        String vat = data.get("[VAT Number]");
        if (vat == null || !vat.matches("\\d{9}")) {
            throw new IllegalArgumentException("VAT inválido (tem de ter 9 dígitos)");
        }
        // Adiciona outras validações conforme necessário
    }
}
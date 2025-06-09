package plugin.impl;

import java.util.Map;

public class ShowProposalValidator {
    public static void validate(Map<String, String> data) {
        String vat = data.get("[VAT Number]");
        if (vat == null || !vat.matches("\\d{9}")) {
            throw new IllegalArgumentException("Invalid VAT number (must have 9 digits)");
        }
        // Adiciona outras validações conforme necessário
    }
}
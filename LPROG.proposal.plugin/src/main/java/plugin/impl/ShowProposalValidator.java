package plugin.impl;

import java.util.Map;

public class ShowProposalValidator {
    public static void validate(Map<String, String> data) {
        // [VAT Number]
        String vat = data.get("[VAT Number]");
        if (vat == null || !vat.matches("\\d{9}")) {
            throw new IllegalArgumentException("Invalid VAT number (must have exactly 9 digits)");
        }

        // [Company name]
        String companyName = data.get("[Company name]");
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty");
        }

        // [Address with postal code and country]
        String address = data.get("[Address with postal code and country]");
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }

        String[] addressParts = address.trim().split(" ");
        String postalCode = null;
        for (String part : addressParts) {
            if (part.matches("\\d{4}-\\d{3}")) {
                postalCode = part;
                break;
            }
        }
        if (postalCode == null) {
            throw new IllegalArgumentException("Postal code missing in address");
        }
        if (!postalCode.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Postal code must follow the format DDDD-DDD");
        }

        String street = address.replace(postalCode, "").trim();
        if (street.isEmpty()) {
            throw new IllegalArgumentException("Street name in address cannot be empty");
        }

        // [proposal number] e [show proposal number]
        String proposalNumber = data.get("[proposal number]");
        String showProposalNumber = data.get("[show proposal number]");
        if (!isValidPositiveNumber(proposalNumber)) {
            throw new IllegalArgumentException("Proposal number must be a positive number and not empty");
        }
        if (!isValidPositiveNumber(showProposalNumber)) {
            throw new IllegalArgumentException("Show proposal number must be a positive number and not empty");
        }

        // [date] e [date of the event]
        String date = data.get("[date]");
        String dateEvent = data.get("[date of the event]");
        if (!isValidDate(date)) {
            throw new IllegalArgumentException("Date must follow the format YYYY-MM-DD and not be empty");
        }
        if (!isValidDate(dateEvent)) {
            throw new IllegalArgumentException("Date of the event must follow the format YYYY-MM-DD and not be empty");
        }

        // CRM Manager Name
        String crmManager = data.get("[CRM Manager Name]");
        if (crmManager == null || crmManager.trim().isEmpty()) {
            throw new IllegalArgumentException("CRM Manager Name cannot be empty");
        }

        // [valor do seguro]/[insurance amount]
        String valorSeguro = data.get("[valor do seguro]");
        if (valorSeguro == null) {
            valorSeguro = data.get("[insurance amount]");
        }
        if (valorSeguro != null) {
            try {
                double valor = Double.parseDouble(valorSeguro);
                if (valor <= 0) throw new IllegalArgumentException("Insurance value must be positive and non-zero");
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Insurance value must be a valid number");
            }
        }

        // [link to show's simulation video]
        String videoLink = data.get("[link to show's simulation video]");
        if (videoLink == null || videoLink.trim().isEmpty()) {
            throw new IllegalArgumentException("Simulation video link cannot be empty");
        }

        // [GPS coordinates of the location]
        String gps = data.get("[GPS coordinates of the location]");
        if (gps == null || gps.trim().isEmpty()) {
            throw new IllegalArgumentException("GPS coordinates cannot be empty");
        }

        // [time of the event]
        String time = data.get("[time of the event]");
        if (time == null || !time.matches("\\d{2}:\\d{2}(:\\d{2})?")) {
            throw new IllegalArgumentException("Time of the event must follow the format HH:mm or HH:mm:ss and not be empty");
        }

        // [duration]
        String duration = data.get("[duration]");
        if (duration == null || !duration.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("Duration must follow the format HH:mm and not be empty");
        }

        // [model]
        String model = data.get("[model]");
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }

        // [quantity]
        String quantity = data.get("[quantity]");
        if (quantity == null || quantity.trim().isEmpty()) {
            throw new IllegalArgumentException("Quantity must be a positive number and not zero");
        }
        for (String q : quantity.split("\\r?\\n")) {
            if (!isValidPositiveNumber(q)) {
                throw new IllegalArgumentException("Quantity must be a positive number and not zero");
            }
        }

        // [position in show]
        String positions = data.get("[position in show]");
        if (positions != null && !positions.trim().isEmpty()) {
            for (String pos : positions.split("\\r?\\n")) {
                if (pos.trim().isEmpty()) {
                    throw new IllegalArgumentException("Position in show cannot be empty");
                }
            }
        }

        // [figure name]
        String figureNames = data.get("[figure name]");
        if (figureNames == null || figureNames.trim().isEmpty()) {
            throw new IllegalArgumentException("Figure name cannot be empty");
        }
        for (String name : figureNames.split("\\r?\\n")) {
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Figure name line cannot be empty");
            }
        }
    }

    private static boolean isValidPositiveNumber(String value) {
        if (value == null) return false;
        try {
            int n = Integer.parseInt(value);
            return n > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static boolean isValidDate(String value) {
        return value != null && value.matches("\\d{4}-\\d{2}-\\d{2}");
    }
}
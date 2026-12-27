package ru.uniprint.model;

import java.math.BigDecimal;

public enum PrintType {
    BW(new BigDecimal("5")),
    COLOR(new BigDecimal("15"));

    private final BigDecimal pricePerPage;

    PrintType(BigDecimal pricePerPage) {
        this.pricePerPage = pricePerPage;
    }

    public BigDecimal pricePerPage() {
        return pricePerPage;
    }

    public static PrintType parse(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Print type is required");
        }
        try {
            return PrintType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown print type: " + value);
        }
    }
}
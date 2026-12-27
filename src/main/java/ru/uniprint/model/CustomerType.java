package ru.uniprint.model;

import java.math.BigDecimal;

public enum CustomerType {
    STUDENT(new BigDecimal("0.10")),
    STAFF(BigDecimal.ZERO);

    private final BigDecimal discount;

    CustomerType(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal discount() {
        return discount;
    }

    public static CustomerType parse(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Customer type is required");
        }
        try {
            return CustomerType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown customer type: " + value);
        }
    }
}
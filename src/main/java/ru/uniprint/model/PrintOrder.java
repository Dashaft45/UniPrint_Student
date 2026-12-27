package ru.uniprint.model;

import java.util.Objects;

public record PrintOrder(
        PrintType type,
        int pages,
        CustomerType customer,
        boolean urgent,
        boolean delivery) {

    public static final int MIN_PAGES = 1;
    public static final int MAX_PAGES = 500;

    public PrintOrder {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(customer, "customer");
        if (pages < MIN_PAGES || pages > MAX_PAGES) {
            throw new IllegalArgumentException(
                "Pages must be between " + MIN_PAGES + " and " + MAX_PAGES + ": " + pages);
        }
    }

    public String toStorageString() {
        return type + ";" + pages + ";" + customer + ";" + urgent + ";" + delivery;
    }
}
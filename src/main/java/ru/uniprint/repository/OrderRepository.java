package ru.uniprint.repository;

import ru.uniprint.model.PrintOrder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderRepository {
    private final List<PrintOrder> orders = new ArrayList<>();

    public void save(PrintOrder order) {
        orders.add(order);
    }

    public List<PrintOrder> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(orders));
    }

    public int size() {
        return orders.size();
    }

    public void clear() {
        orders.clear();
    }
}
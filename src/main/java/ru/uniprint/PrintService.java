package ru.uniprint;

import ru.uniprint.model.CustomerType;
import ru.uniprint.model.PrintOrder;
import ru.uniprint.model.PrintType;
import ru.uniprint.pricing.PriceCalculator;
import ru.uniprint.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

public class PrintService {
    private final OrderRepository repository;
    private final PriceCalculator calculator;

    public PrintService() {
        this(new OrderRepository(), new PriceCalculator());
    }

    public PrintService(OrderRepository repository, PriceCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public String submit(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        PrintType printType = PrintType.parse(type);
        CustomerType customerType = CustomerType.parse(customer);
        PrintOrder order = new PrintOrder(printType, pages, customerType, urgent, delivery);

        BigDecimal total = calculator.calculate(order);
        repository.save(order);

        System.out.println("Order created");
        System.out.println("Price: " + total);

        return "OK:" + total;
    }

    public void printReport() {
        for (PrintOrder order : repository.findAll()) {
            System.out.println(order.toStorageString());
        }
    }

    public void clearHistory() {
        repository.clear();
    }

    public List<PrintOrder> allOrders() {
        return repository.findAll();
    }
}
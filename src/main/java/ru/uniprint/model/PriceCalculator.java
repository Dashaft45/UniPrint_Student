package ru.uniprint.pricing;

import ru.uniprint.model.PrintOrder;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PriceCalculator {
    private static final BigDecimal URGENT_FEE = new BigDecimal("100");
    private static final BigDecimal DELIVERY_FEE = new BigDecimal("200");

    public BigDecimal calculate(PrintOrder order) {
        BigDecimal printCost = order.type().pricePerPage()
            .multiply(BigDecimal.valueOf(order.pages()));

        // Скидка применяется ТОЛЬКО к стоимости печати.
        BigDecimal discount = printCost.multiply(order.customer().discount());
        BigDecimal total = printCost.subtract(discount);

        if (order.urgent()) {
            total = total.add(URGENT_FEE);
        }
        if (order.delivery()) {
            total = total.add(DELIVERY_FEE);
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
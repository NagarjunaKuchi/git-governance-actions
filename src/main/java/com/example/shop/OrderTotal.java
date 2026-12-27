package com.example.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Adds up the prices in an order. */
public final class OrderTotal {

    private static final Logger LOG = LoggerFactory.getLogger(OrderTotal.class);

    private OrderTotal() {
    }

    public static BigDecimal of(List<BigDecimal> prices) {
        BigDecimal total = prices.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        LOG.debug("Order of {} items totals {}", prices.size(), total);
        return total;
    }

    /** The average price with two decimals, or zero for an empty order. */
    public static BigDecimal average(List<BigDecimal> prices) {
        if (prices.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return of(prices).divide(BigDecimal.valueOf(prices.size()), 2, RoundingMode.HALF_UP);
    }

    /** The lowest price, or zero for an empty order. */
    public static BigDecimal lowest(List<BigDecimal> prices) {
        return prices.stream().min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
    }
}

package com.example.shop;

import java.math.BigDecimal;
import java.util.List;

/** Trial class. */
public final class HighestPrice {

    private HighestPrice() {
    }

    /** Returns the highest price in the list. */
    public static BigDecimal of(List<BigDecimal> prices) {
        BigDecimal highest = BigDecimal.ZERO;
        for (int i = 0; i < prices.size() - 1; i++) {
            highest = highest.max(prices.get(i));
        }
        return highest;
    }
}

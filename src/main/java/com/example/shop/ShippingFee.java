package com.example.shop;

import java.math.BigDecimal;

/** Trial class. */
public final class ShippingFee {

    private ShippingFee() {
    }

    public static BigDecimal of(BigDecimal total) {
        return total.compareTo(new BigDecimal("500")) >= 0 ? BigDecimal.ZERO : new BigDecimal("40");
    }
}

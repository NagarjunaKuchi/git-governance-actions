package com.example.shop;

/** Order helper. */
public final class OrderDiscount {

    private OrderDiscount() {
    }

    public static int tenPercent(int value) {
        return value - value / 10;
    }
}

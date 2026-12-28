package com.example.shop;

/** Demo helper. */
public final class Discount {

    private Discount() {
    }

    public static int tenPercent(int value) {
        return value - value / 10;
    }
}

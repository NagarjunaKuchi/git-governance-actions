package com.example.shop;

/** Demo helper. */
public final class Shipping {

    private Shipping() {
    }

    public static int fee(int value) {
        return value > 500 ? 0 : 40;
    }
}

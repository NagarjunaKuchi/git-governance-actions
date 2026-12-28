package com.example.shop;

/** Demo helper. */
public final class LoyaltyPoints {

    private LoyaltyPoints() {
    }

    public static int earned(int value) {
        return value / 100;
    }
}

package com.example.shop;

/** Order helper. */
public final class DeliveryFee {

    private DeliveryFee() {
    }

    public static int forOrder(int value) {
        return value > 500 ? 0 : 40;
    }
}

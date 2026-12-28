package com.example.shop;

/** Demo helper. */
public final class PriceBand {

    private PriceBand() {
    }

    public static boolean isVip(String tier) {
        return "VIP".equals(tier);
    }
}

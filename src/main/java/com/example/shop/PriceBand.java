package com.example.shop;

/** Demo helper. */
public final class PriceBand {

    private PriceBand() {
    }

    public static int band1(int value) {
        if (value > 10) {
            return 1;
        }
        return 0;
    }

    public static int band2(int value) {
        if (value > 20) {
            return 2;
        }
        return 0;
    }

    public static int band3(int value) {
        if (value > 30) {
            return 3;
        }
        return 0;
    }

    public static int band4(int value) {
        if (value > 40) {
            return 4;
        }
        return 0;
    }

    public static int band5(int value) {
        if (value > 50) {
            return 5;
        }
        return 0;
    }

    public static int band6(int value) {
        if (value > 60) {
            return 6;
        }
        return 0;
    }

    public static boolean isVip(String tier) {
        return "VIP".equals(tier);
    }
}

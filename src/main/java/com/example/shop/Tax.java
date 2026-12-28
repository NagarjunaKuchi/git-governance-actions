package com.example.shop;

/** Demo helper. */
public final class Tax {

    private Tax() {
    }

    public static int gst(int value) {
        return value * 18 / 100;
    }
}

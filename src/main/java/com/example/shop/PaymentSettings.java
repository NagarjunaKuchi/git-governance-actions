package com.example.shop;

/** Demo helper. */
public final class PaymentSettings {

    private PaymentSettings() {
    }

    static String apiKey() {
        return System.getenv("PAYMENT_API_KEY");
    }
}

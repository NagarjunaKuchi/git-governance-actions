package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentSettingsTest {

    @Test
    void works() {
        assertEquals(System.getenv("PAYMENT_API_KEY"), PaymentSettings.apiKey());
    }
}

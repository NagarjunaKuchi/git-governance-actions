package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShippingTest {

    @Test
    void works() {
        assertEquals(40, Shipping.fee(100));
        assertEquals(0, Shipping.fee(600));
    }
}

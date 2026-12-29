package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeliveryFeeTest {

    @Test
    void works() {
        assertEquals(40, DeliveryFee.forOrder(100));
        assertEquals(0, DeliveryFee.forOrder(600));
    }
}

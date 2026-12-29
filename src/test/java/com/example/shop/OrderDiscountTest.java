package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class OrderDiscountTest {

    @Test
    void works() {
        assertEquals(90, OrderDiscount.tenPercent(100));
    }
}

package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DiscountTest {

    @Test
    void works() {
        assertEquals(90, Discount.tenPercent(100));
    }
}

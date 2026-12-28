package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PriceBandTest {

    @Test
    void works() {
        assertEquals(true, PriceBand.isVip("VIP"));
        assertEquals(false, PriceBand.isVip("NEW"));
    }
}

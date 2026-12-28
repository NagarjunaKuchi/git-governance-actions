package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GiftWrapTest {

    @Test
    void works() {
        assertEquals(50, GiftWrap.charge(2));
    }
}

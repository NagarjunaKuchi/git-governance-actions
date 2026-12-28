package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightTest {

    @Test
    void works() {
        assertEquals(2000, Weight.grams(2));
    }
}

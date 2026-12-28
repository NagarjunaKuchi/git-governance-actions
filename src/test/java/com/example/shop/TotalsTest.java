package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TotalsTest {

    @Test
    void works() {
        assertEquals(8, Totals.doubled(4));
    }
}

package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxTest {

    @Test
    void works() {
        assertEquals(18, Tax.gst(100));
    }
}

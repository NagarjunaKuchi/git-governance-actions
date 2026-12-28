package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionTest {

    @Test
    void works() {
        assertEquals(2, Region.code(1));
    }
}

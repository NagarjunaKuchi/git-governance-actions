package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionsTest {

    @Test
    void works() {
        assertEquals(1, Region1.code());
        assertEquals(2, Region2.code());
        assertEquals(3, Region3.code());
        assertEquals(4, Region4.code());
        assertEquals(5, Region5.code());
        assertEquals(6, Region6.code());
        assertEquals(7, Region7.code());
        assertEquals(8, Region8.code());
        assertEquals(9, Region9.code());
        assertEquals(10, Region10.code());
        assertEquals(11, Region11.code());
        assertEquals(12, Region12.code());
    }
}

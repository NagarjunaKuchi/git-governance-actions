package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashbackTest {

    @Test
    void works() {
        assertEquals(10, Cashback.amount(100));
    }
}

package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashbackTest {

    @Test
    void works() {
        assertEquals(5, Cashback.amount(100));
    }
}

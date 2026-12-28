package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class InvoiceTest {

    @Test
    void works() {
        assertEquals(2, Invoice.number(1));
    }
}

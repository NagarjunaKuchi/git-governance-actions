package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderTotalTest {

    @Test
    void addsThePrices() {
        assertEquals(new BigDecimal("12.50"), OrderTotal.of(List.of(new BigDecimal("10.00"), new BigDecimal("2.50"))));
    }

    @Test
    void anEmptyOrderIsZero() {
        assertEquals(BigDecimal.ZERO, OrderTotal.of(List.of()));
    }

    @Test
    void takesTheDiscountOff() {
        assertEquals(new BigDecimal("90.00"), OrderTotal.discounted(new BigDecimal("100.00"), 10));
    }
}

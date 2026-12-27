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
    void averagesThePrices() {
        List<BigDecimal> prices = List.of(new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("2.00"));
        assertEquals(new BigDecimal("1.67"), OrderTotal.average(prices));
        assertEquals(BigDecimal.ZERO, OrderTotal.average(List.of()));
    }

    @Test
    void findsTheLowestPrice() {
        List<BigDecimal> prices = List.of(new BigDecimal("3.00"), new BigDecimal("1.00"), new BigDecimal("2.00"));
        assertEquals(new BigDecimal("1.00"), OrderTotal.lowest(prices));
        assertEquals(BigDecimal.ZERO, OrderTotal.lowest(List.of()));
    }
}

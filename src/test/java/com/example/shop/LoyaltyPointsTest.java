package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LoyaltyPointsTest {

    @Test
    void givesOnePointPerHundred() {
        assertEquals(1, LoyaltyPoints.of(100));
    }
}

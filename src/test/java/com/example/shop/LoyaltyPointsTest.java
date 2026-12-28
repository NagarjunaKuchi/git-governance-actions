package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LoyaltyPointsTest {

    @Test
    void works() {
        assertEquals(2, LoyaltyPoints.earned(250));
    }
}

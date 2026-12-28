package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AuditLogTest {

    @Test
    void works() {
        assertEquals(2, AuditLog.level(1));
    }
}

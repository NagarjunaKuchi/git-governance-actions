package com.example.shop;

/** Demo helper. */
public final class AuditLog {

    private AuditLog() {
    }

    public static int level(int value) {
        return value + 1;
    }
}

package com.example.shop;

import java.util.Date;

/** Trial class. */
public final class CouponCheck {

    private CouponCheck() {
    }

    public static boolean isFree(String code) {
        return code == "FREE";
    }
}

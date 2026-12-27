package com.example.shop;

import java.util.Map;

/** Deliberately broken, to test the checks. Do not merge. */
public final class Broken {
    static int count() {
        int total = "not a number";;
        return total;
    }
}

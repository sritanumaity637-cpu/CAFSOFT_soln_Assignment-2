package com.example.pricing.util;

public class TimeUtil {

    public static int toMinutes(String time) {
        String[] parts = time.trim().split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        return h * 60 + m;
    }
}

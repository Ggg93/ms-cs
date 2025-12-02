package ru.gl.ms_cs.util;

import java.security.SecureRandom;

public class StringUtils {

    private static final String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!?+.,";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }

    public static String trimToSize(String s, int size) {
        if (s == null) return null;
        return s.length() <= size ? s : s.substring(0, size);
    }

    public static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHAR_POOL.charAt(RANDOM.nextInt(CHAR_POOL.length())));
        }
        return sb.toString();
    }
}

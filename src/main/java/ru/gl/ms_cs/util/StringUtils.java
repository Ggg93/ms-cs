package ru.gl.ms_cs.util;

public class StringUtils {

    public static boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }

    public static String trimToSize(String s, int size) {
        if (s == null) return null;
        return s.length() <= size ? s : s.substring(0, size);
    }
}

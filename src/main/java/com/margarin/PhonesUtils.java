package com.margarin;

public class PhonesUtils {
    public static String normalizePhoneNumber(String phoneNumber) {
        return phoneNumber.replaceAll("[\\s()\\-]", "");
    }
}

package csc213.weddingplanner.utility;

import java.time.LocalDate;

public class InputValidator {

    public static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isPositiveDouble(String text) {
        if (!hasText(text)) return false;
        try {
            return Double.parseDouble(text.trim()) > 0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean isNonNegativeDouble(String text) {
        if (!hasText(text)) return false;
        try {
            return Double.parseDouble(text.trim()) >= 0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean isPositiveInt(String text) {
        if (!hasText(text)) return false;
        try {
            return Integer.parseInt(text.trim()) > 0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean isNonNegativeInt(String text) {
        if (!hasText(text)) return false;
        try {
            return Integer.parseInt(text.trim()) >= 0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean isValidDiscountPercent(double discount) {
        return discount >= 0 && discount <= 50;
    }

    public static boolean isValidUrl(String url) {
        if (!hasText(url)) return false;
        String trimmed = url.trim();
        return trimmed.startsWith("http://") || trimmed.startsWith("https://");
    }

    public static boolean isValidDate(LocalDate date) {
        return date != null;
    }
}

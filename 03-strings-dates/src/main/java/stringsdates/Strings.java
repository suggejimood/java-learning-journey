package stringsdates;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Strings {

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        return s.equalsIgnoreCase(reverse(s));
    }

    public static String joinWords(String[] words, String sep) {
        return String.join(sep, words);
    }

    public static String maskCard(String number) {
        int visible = 4;

        if (number.length() <= visible) {
            return number;
        }

        int hidden = number.length() - visible;

        return "*".repeat(hidden) + number.substring(hidden);
    }

    public static boolean literalVsNew() {
        String literal = "java";
        String created = new String("java");

        return literal == created;
    }

    public static String invoiceLine(String item, int qty, BigDecimal price) {
        BigDecimal total = price.multiply(BigDecimal.valueOf(qty)).setScale(2, RoundingMode.HALF_UP);
        
        return "%s x%d = %s".formatted(item, qty, total);
    }

    public static String productJson(String name, int stock) {
        return """
                {
                  "name": "%s",
                  "stock": %d
                }""".formatted(name, stock);
    }
}

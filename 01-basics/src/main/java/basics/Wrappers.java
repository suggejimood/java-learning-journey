package basics;

import java.math.BigDecimal;

public class Wrappers {

    public static int parse(String s) {
        return Integer.parseInt(s);
    }

    public static boolean sameReference(Integer a, Integer b) {
        return a == b;
    }

    public static boolean sameValue(Integer a, Integer b) {
        return a.equals(b);
    }

    public static BigDecimal addPrices(String a, String b) {
        return new BigDecimal(a).add(new BigDecimal(b));
    }
}

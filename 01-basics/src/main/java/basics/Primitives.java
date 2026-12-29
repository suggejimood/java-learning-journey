package basics;

import java.util.Locale;

public class Primitives {

    private static int intValue;
    private static long longValue;
    private static double doubleValue;
    private static boolean booleanValue;
    private static char charValue;
    private static String stringValue;

    public static String defaultValues() {
        return "int=" + intValue
                + ", long=" + longValue
                + ", double=" + doubleValue
                + ", boolean=" + booleanValue
                + ", char=" + (int) charValue
                + ", String=" + stringValue;
    }

    public static String declarationStyles() {
        String name = "Mehmet";
        final int age = 29;
        var height = 1.80;

        return String.format(Locale.ROOT, "%s %d %.2f", name, age, height);
    }

    public static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    public static int truncateToInt(double d) {
        return (int) d;
    }

    public static int addOverflow(int a, int b) {
        return a + b;
    }

    public static int addSafe(int a, int b) {
        return Math.addExact(a, b);
    }

    public static char nextChar(char c) {
        return (char) (c + 1);
    }
}

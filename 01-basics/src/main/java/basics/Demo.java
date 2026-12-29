package basics;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Primitives ---");
        System.out.println("defaultValues: " + Primitives.defaultValues());
        System.out.println("declarationStyles: " + Primitives.declarationStyles());
        System.out.println("celsiusToFahrenheit(100): " + Primitives.celsiusToFahrenheit(100));
        System.out.println("truncateToInt(-2.9): " + Primitives.truncateToInt(-2.9));
        System.out.println("addOverflow(MAX, 1): " + Primitives.addOverflow(Integer.MAX_VALUE, 1));
        System.out.println("nextChar('a'): " + Primitives.nextChar('a'));

        try {
            Primitives.addSafe(Integer.MAX_VALUE, 1);
        } catch (ArithmeticException e) {
            System.out.println("addSafe(MAX, 1): " + e.getMessage());
        }

        System.out.println("--- Wrappers ---");
        System.out.println("parse(\"42\"): " + Wrappers.parse("42"));
        System.out.println("sameReference(127, 127): " + Wrappers.sameReference(127, 127));
        System.out.println("sameReference(128, 128): " + Wrappers.sameReference(128, 128));
        System.out.println("sameValue(128, 128): " + Wrappers.sameValue(128, 128));
        System.out.println("0.1 + 0.2 (double): " + (0.1 + 0.2));
        System.out.println("addPrices(\"0.1\", \"0.2\"): " + Wrappers.addPrices("0.1", "0.2"));
    }
}

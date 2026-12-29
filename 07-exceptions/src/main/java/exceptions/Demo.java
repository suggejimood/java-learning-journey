package exceptions;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Basic ---");
        System.out.println("parseOrDefault(\"abc\", 10): " + Basic.parseOrDefault("abc", 10));
        System.out.println("divide(10, 2): " + Basic.divide(10, 2));
        try {
            Basic.divide(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("divide(10, 0): " + e.getMessage());
        }

        String[] langs = { "go", "java" };
        System.out.println("safeGet(\"1\"): " + Basic.safeGet(langs, "1"));
        System.out.println("safeGet(\"9\"): " + Basic.safeGet(langs, "9"));
        System.out.println("safeGet(\"x\"): " + Basic.safeGet(langs, "x"));
        System.out.println("finallyOrder: " + Basic.finallyOrder());

        System.out.println("--- Custom ---");
        try {
            System.out.println("withdraw(1000, 300): " + Custom.withdraw(1000, 300));
            Custom.withdraw(1000, 1500);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage() + " (missing: " + e.missing() + ")");
        }

        System.out.println("readPort(\"8080\"): " + Custom.readPort("8080"));
        try {
            Custom.readPort("abc");
        } catch (ConfigException e) {
            System.out.println(e.getMessage() + ", cause: " + e.getCause().getClass().getSimpleName());
        }

        System.out.println("--- Resources ---");
        System.out.println("closeOrder: " + Resources.closeOrder());
        System.out.println("suppressedCount: " + Resources.suppressedCount());
    }
}

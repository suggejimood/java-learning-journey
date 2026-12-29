package exceptions;

public class Basic {

    public static int parseOrDefault(String s, int def) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Bölen sıfır olamaz: " + a + " / " + b);
        }
        return a / b;
    }

    public static String safeGet(String[] arr, String index) {
        try {
            return arr[Integer.parseInt(index)];
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            return "yok";
        }
    }

    public static String finallyOrder() {
        StringBuilder log = new StringBuilder();
        try {
            log.append("try");
            throw new IllegalStateException();
        } catch (IllegalStateException e) {
            log.append(" -> catch");
        } finally {
            log.append(" -> finally");
        }
        return log.toString();
    }
}

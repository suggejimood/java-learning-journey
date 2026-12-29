package controlflow;

public class Branches {

    public static int max(int a, int b) {
        return a > b ? a : b;
    }

    public static String grade(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else {
            return "F";
        }
    }

    public static String dayType(int day) {
        return switch (day) {
            case 1, 2, 3, 4, 5 -> "hafta içi";
            case 6, 7 -> "hafta sonu";
            default -> "geçersiz";
        };
    }

    public static int daysInMonth(int month, int year) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
                yield leap ? 29 : 28;
            }
            default -> throw new IllegalArgumentException("Geçersiz ay: " + month);
        };
    }
}

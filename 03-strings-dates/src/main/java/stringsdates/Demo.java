package stringsdates;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Strings ---");
        System.out.println("reverse: " + Strings.reverse("Java"));
        System.out.println("isPalindrome(\"Kayak\"): " + Strings.isPalindrome("Kayak"));
        System.out.println("joinWords: " + Strings.joinWords(new String[] { "go", "java", "rust" }, ", "));
        System.out.println("maskCard: " + Strings.maskCard("1234567812345678"));
        System.out.println("literalVsNew: " + Strings.literalVsNew());
        System.out.println("invoiceLine: " + Strings.invoiceLine("Kalem", 3, new BigDecimal("15")));
        System.out.println("productJson:\n" + Strings.productJson("Kalem", 40));

        System.out.println("--- Dates ---");
        LocalDate birth = LocalDate.of(2000, 12, 30);
        LocalDate today = LocalDate.of(2026, 12, 29);
        System.out.println("age: " + Dates.age(birth, today));
        System.out.println("daysBetween: " + Dates.daysBetween(today, LocalDate.of(2027, 1, 1)));
        System.out.println("formatTr: " + Dates.formatTr(today));
        System.out.println("parseTr: " + Dates.parseTr("01.01.2027"));

        ZonedDateTime istanbul = ZonedDateTime.of(2026, 12, 29, 17, 0, 0, 0, ZoneId.of("Europe/Istanbul"));
        System.out.println("toZone: " + Dates.toZone(istanbul, "America/New_York"));
        System.out.println("humanize: " + Dates.humanize(Duration.ofMinutes(135)));
    }
}

package localization;

import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class Demo {

    public static void main(String[] args) throws ParseException {
        for (Locale locale : List.of(Locale.of("tr", "TR"), Locale.US)) {
            System.out.println("--- " + locale + " ---");
            System.out.println("greeting: " + Messages.greeting(locale));
            System.out.println("cartItems: " + Messages.cartItems(locale, "Mehmet", 3));
            System.out.println("currency: " + Formats.currency(new BigDecimal("1234.5"), locale));
            System.out.println("percent: " + Formats.percent(0.18, locale));
            System.out.println("compact: " + Formats.compact(1_200_000, locale));
            System.out.println("parseNumber(\"1.234,56\"): " + Formats.parseNumber("1.234,56", locale));
            System.out.println("longDate: " + Formats.longDate(LocalDate.of(2026, 12, 29), locale));
            System.out.println("upper: " + Formats.upper("istanbul", locale));
        }
    }
}

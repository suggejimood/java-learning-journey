package localization;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Formats {

    public static String currency(BigDecimal amount, Locale locale) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }

    public static String percent(double ratio, Locale locale) {
        return NumberFormat.getPercentInstance(locale).format(ratio);
    }

    public static String compact(long n, Locale locale) {
        NumberFormat format = NumberFormat.getCompactNumberInstance(locale, NumberFormat.Style.SHORT);
        format.setMaximumFractionDigits(1);
        
        return format.format(n);
    }

    public static Number parseNumber(String s, Locale locale) throws ParseException {
        return NumberFormat.getInstance(locale).parse(s);
    }

    public static String longDate(LocalDate d, Locale locale) {
        return d.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale));
    }

    public static String upper(String s, Locale locale) {
        return s.toUpperCase(locale);
    }
}

package stringsdates;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Dates {

    private static final DateTimeFormatter TR_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static int age(LocalDate birth, LocalDate today) {
        return Period.between(birth, today).getYears();
    }

    public static long daysBetween(LocalDate a, LocalDate b) {
        return ChronoUnit.DAYS.between(a, b);
    }

    public static String formatTr(LocalDate d) {
        return d.format(TR_FORMAT);
    }

    public static LocalDate parseTr(String s) {
        return LocalDate.parse(s, TR_FORMAT);
    }

    public static ZonedDateTime toZone(ZonedDateTime t, String zoneId) {
        return t.withZoneSameInstant(ZoneId.of(zoneId));
    }

    public static String humanize(Duration d) {
        return "%d sa %d dk".formatted(d.toHours(), d.toMinutesPart());
    }
}

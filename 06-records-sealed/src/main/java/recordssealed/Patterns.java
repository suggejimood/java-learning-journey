package recordssealed;

import recordssealed.Payment.Card;
import recordssealed.Payment.Cash;
import recordssealed.Payment.Transfer;

public class Patterns {

    private static final long TRANSFER_FEE = 500;

    public static int lengthOf(Object o) {
        if (o instanceof String s) {
            return s.length();
        }
        return -1;
    }

    public static String describe(Payment p) {
        return switch (p) {
            case Card card -> "Kart: " + card.number();
            case Transfer transfer -> "Havale: " + transfer.iban();
            case Cash cash -> "Nakit: " + cash.money().amount();
        };
    }

    public static long fee(Payment p) {
        return switch (p) {
            case Card(String _, Money(long amount, String _)) -> amount * 2 / 100;
            case Transfer _ -> TRANSFER_FEE;
            case Cash _ -> 0;
        };
    }

    public static String classify(Object o) {
        return switch (o) {
            case null -> "null";
            case Integer i when i > 0 -> "pozitif sayı";
            case Integer _ -> "sıfır veya negatif sayı";
            case String s -> "metin (" + s.length() + ")";
            default -> "diğer: " + o.getClass().getSimpleName();
        };
    }

    public static String currencyOf(Payment p) {
        return switch (p) {
            case Card(_, Money(_, String currency)) -> currency;
            case Transfer(_, Money(_, String currency)) -> currency;
            case Cash(Money(_, String currency)) -> currency;
        };
    }
}

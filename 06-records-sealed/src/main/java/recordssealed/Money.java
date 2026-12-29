package recordssealed;

public record Money(long amount, String currency) {

    public Money {
        if (amount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz: " + amount);
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Para birimi boş olamaz");
        }
    }

    public static Money tl(long amount) {
        return new Money(amount, "TRY");
    }

    public Money plus(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Para birimleri farklı: " + currency + ", " + other.currency);
        }
        return new Money(amount + other.amount, currency);
    }
}

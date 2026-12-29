package recordssealed;

import recordssealed.Payment.Card;
import recordssealed.Payment.Cash;
import recordssealed.Payment.Transfer;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Money ---");
        Money total = Money.tl(1500).plus(Money.tl(500));
        System.out.println("plus: " + total);
        System.out.println("equals: " + total.equals(Money.tl(2000)));

        try {
            Money.tl(100).plus(new Money(100, "USD"));
        } catch (IllegalArgumentException e) {
            System.out.println("farklı birim: " + e.getMessage());
        }

        try {
            Money.tl(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("negatif tutar: " + e.getMessage());
        }

        System.out.println("--- Payment ---");
        Payment[] payments = {
                new Card("**** 5678", Money.tl(10000)),
                new Transfer("TR00 TEST", Money.tl(10000)),
                new Cash(new Money(10000, "EUR"))
        };
        for (Payment payment : payments) {
            System.out.println(Patterns.describe(payment) + ", komisyon: " + Patterns.fee(payment)
                    + ", birim: " + Patterns.currencyOf(payment));
        }

        System.out.println("--- Patterns ---");
        System.out.println("lengthOf(\"java\"): " + Patterns.lengthOf("java"));
        System.out.println("lengthOf(42): " + Patterns.lengthOf(42));

        Object[] values = { null, 7, -7, "java", 3.14 };
        for (Object value : values) {
            System.out.println("classify(" + value + "): " + Patterns.classify(value));
        }
    }
}

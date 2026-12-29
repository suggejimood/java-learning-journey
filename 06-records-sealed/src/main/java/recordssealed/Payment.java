package recordssealed;

public sealed interface Payment {

    record Card(String number, Money money) implements Payment {
    }

    record Transfer(String iban, Money money) implements Payment {
    }

    record Cash(Money money) implements Payment {
    }
}

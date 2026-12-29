package interfacesenums;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Notifier ---");
        Notifier email = Notifier.of("email");
        Notifier sms = Notifier.of("sms");
        System.out.println(email.send("Siparişin hazır"));
        System.out.println(sms.sendUrgent("Sunucu kapandı"));

        System.out.println("--- OrderStatus ---");
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + " (" + status.label() + ") -> " + status.next()
                    + ", iptal: " + status.canCancel());
        }

        System.out.println("--- Enums ---");
        System.out.println("parseStatus(\"paid\"): " + Enums.parseStatus("paid"));
        System.out.println("parseStatus(\"yok\"): " + Enums.parseStatus("yok"));

        OrderStatus[] orders = { OrderStatus.SHIPPED, OrderStatus.PENDING, OrderStatus.SHIPPED };
        System.out.println("countByStatus: " + Enums.countByStatus(orders));

        for (Enums.Operation operation : Enums.Operation.values()) {
            System.out.println(operation + "(6, 3): " + operation.apply(6, 3));
        }
    }
}

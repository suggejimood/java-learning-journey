package interfacesenums;

public interface Notifier {

    String send(String message);

    default String sendUrgent(String message) {
        return send("ACİL: " + message);
    }

    static Notifier of(String type) {
        return switch (type) {
            case "email" -> new EmailNotifier();
            case "sms" -> new SmsNotifier();
            default -> throw new IllegalArgumentException("Bilinmeyen kanal: " + type);
        };
    }
}

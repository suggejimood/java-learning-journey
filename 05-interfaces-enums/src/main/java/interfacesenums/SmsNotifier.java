package interfacesenums;

public class SmsNotifier implements Notifier {

    @Override
    public String send(String message) {
        return "[SMS] " + message;
    }
}

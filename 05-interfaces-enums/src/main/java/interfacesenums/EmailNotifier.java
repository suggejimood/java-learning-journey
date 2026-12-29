package interfacesenums;

public class EmailNotifier implements Notifier {

    @Override
    public String send(String message) {
        return "[EMAIL] " + message;
    }
}

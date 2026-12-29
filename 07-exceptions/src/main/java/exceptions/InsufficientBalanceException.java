package exceptions;

public class InsufficientBalanceException extends Exception {

    private final long missing;

    public InsufficientBalanceException(long missing) {
        super("Yetersiz bakiye, eksik tutar: " + missing);
        
        this.missing = missing;
    }

    public long missing() {
        return missing;
    }
}

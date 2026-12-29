package exceptions;

public class Custom {

    public static long withdraw(long balance, long amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(amount - balance);
        }
        
        return balance - amount;
    }

    public static int readPort(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ConfigException("Geçersiz port: " + value, e);
        }
    }
}

package oop;

public class SavingsAccount extends BankAccount {

    private static final long MIN_WITHDRAWAL = 100;

    private final double rate;

    public SavingsAccount(String owner, long balance, double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Faiz oranı negatif olamaz: " + rate);
        }
        
        super(owner, balance);
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }

    @Override
    public boolean withdraw(long amount) {
        if (amount < MIN_WITHDRAWAL) {
            return false;
        }

        return super.withdraw(amount);
    }
}

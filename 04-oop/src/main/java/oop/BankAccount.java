package oop;

public class BankAccount {

    private static int accountCount;

    private final String owner;
    private long balance;

    public BankAccount(String owner, long balance) {
        this.owner = owner;
        this.balance = balance;
        accountCount++;
    }

    public BankAccount(String owner) {
        this(owner, 0);
    }

    public String getOwner() {
        return owner;
    }

    public long getBalance() {
        return balance;
    }

    public void deposit(long amount) {
        balance += amount;
    }

    public boolean withdraw(long amount) {
        if (amount > balance) {
            return false;
        }

        balance -= amount;
        
        return true;
    }

    public static int accountCount() {
        return accountCount;
    }

    @Override
    public String toString() {
        return owner + ": " + balance;
    }
}

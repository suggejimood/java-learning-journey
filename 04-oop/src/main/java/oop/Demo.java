package oop;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- BankAccount ---");
        BankAccount account = new BankAccount("Mehmet");
        account.deposit(2000);
        System.out.println("withdraw(500): " + account.withdraw(500));
        System.out.println("withdraw(9999): " + account.withdraw(9999));
        System.out.println("toString: " + account);

        System.out.println("--- SavingsAccount ---");
        BankAccount savings = new SavingsAccount("Ada", 5000, 0.4);
        System.out.println("withdraw(50): " + savings.withdraw(50));
        System.out.println("withdraw(1000): " + savings.withdraw(1000));
        System.out.println("toString: " + savings);

        try {
            new SavingsAccount("Hatalı", 1000, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("negatif oran: " + e.getMessage());
        }
        System.out.println("accountCount: " + BankAccount.accountCount());

        System.out.println("--- Shapes ---");
        Shapes.Shape[] shapes = { new Shapes.Circle(1), new Shapes.Rectangle(2, 3) };
        System.out.println("totalArea: " + Shapes.totalArea(shapes));

        System.out.println("--- InitOrder ---");
        System.out.println("1. çağrı: " + InitOrder.initOrder());
        System.out.println("2. çağrı: " + InitOrder.initOrder());
    }
}

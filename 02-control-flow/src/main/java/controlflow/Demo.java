package controlflow;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Branches ---");
        System.out.println("max(3, 7): " + Branches.max(3, 7));
        System.out.println("grade(85): " + Branches.grade(85));
        System.out.println("dayType(6): " + Branches.dayType(6));
        System.out.println("daysInMonth(2, 2024): " + Branches.daysInMonth(2, 2024));
        System.out.println("daysInMonth(2, 1900): " + Branches.daysInMonth(2, 1900));

        System.out.println("--- Loops ---");
        System.out.println("sumTo(100): " + Loops.sumTo(100));
        System.out.println("digitCount(0): " + Loops.digitCount(0));
        System.out.println("digitCount(-1234): " + Loops.digitCount(-1234));
        System.out.println("fizzBuzz(15): " + Loops.fizzBuzz(15));
        System.out.println("sumOdd: " + Loops.sumOdd(new int[] { 1, 2, 3, 4, -5 }));
        System.out.println("firstNegative: " + Loops.firstNegative(new int[] { 4, 2, -1, -8 }));

        int[][] grid = { { 1, 2 }, { 3, 4 } };
        System.out.println("contains(grid, 3): " + Loops.contains(grid, 3));
        System.out.println("contains(grid, 9): " + Loops.contains(grid, 9));
    }
}

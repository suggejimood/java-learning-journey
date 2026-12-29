package controlflow;

public class Loops {

    public static int sumTo(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static int digitCount(int n) {
        int count = 0;

        do {
            n /= 10;
            count++;
        } while (n != 0);

        return count;
    }

    public static String fizzBuzz(int n) {
        StringBuilder result = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            if (i > 1) {
                result.append(" ");
            }
            if (i % 15 == 0) {
                result.append("FizzBuzz");
            } else if (i % 3 == 0) {
                result.append("Fizz");
            } else if (i % 5 == 0) {
                result.append("Buzz");
            } else {
                result.append(i);
            }
        }

        return result.toString();
    }

    public static int sumOdd(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            if (num % 2 == 0) {
                continue;
            }
            sum += num;
        }

        return sum;
    }

    public static int firstNegative(int[] nums) {
        int index = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                index = i;
                break;
            }
        }

        return index;
    }

    public static boolean contains(int[][] grid, int target) {
        boolean found = false;
        
        search:
        for (int[] row : grid) {
            for (int value : row) {
                if (value == target) {
                    found = true;
                    break search;
                }
            }
        }

        return found;
    }
}

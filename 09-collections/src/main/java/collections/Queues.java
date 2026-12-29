package collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Queues {

    public static boolean balanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> stack.push(')');
                case '[' -> stack.push(']');
                case '{' -> stack.push('}');
                case ')', ']', '}' -> {
                    if (stack.isEmpty() || stack.pop() != c) {
                        return false;
                    }
                }
                default -> {
                }
            }
        }

        return stack.isEmpty();
    }

    public static List<Integer> smallest(List<Integer> list, int k) {
        Queue<Integer> queue = new PriorityQueue<>(list);
        List<Integer> result = new ArrayList<>();
        while (result.size() < k && !queue.isEmpty()) {
            result.add(queue.poll());
        }
        return result;
    }
}

package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Lists ---");
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        System.out.println("removeEvens: " + Lists.removeEvens(numbers));
        System.out.println("evensWithIterator: " + Lists.evensWithIterator(numbers));
        System.out.println("reversedCopy: " + Lists.reversedCopy(List.of("a", "b", "c")));

        System.out.println("--- SetsMaps ---");
        System.out.println("intersection: " + SetsMaps.intersection(Set.of(1, 2, 3), Set.of(2, 3, 4)));
        System.out.println("uniqueInOrder: " + SetsMaps.uniqueInOrder(List.of("go", "java", "go", "rust")));
        System.out.println("wordCount: " + SetsMaps.wordCount("java go java Rust go java"));
        System.out.println("groupByFirstLetter: "
                + SetsMaps.groupByFirstLetter(List.of("java", "go", "jvm", "gin")));

        System.out.println("--- Queues ---");
        System.out.println("balanced(\"{[()]}\"): " + Queues.balanced("{[()]}"));
        System.out.println("balanced(\"([)]\"): " + Queues.balanced("([)]"));
        System.out.println("smallest: " + Queues.smallest(List.of(9, 4, 7, 1, 8), 3));

        System.out.println("--- Employee ---");
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Zeynep", 900), new Employee("Ali", 700), new Employee("Can", 700)));
        System.out.println("bySalaryThenName: " + Employee.bySalaryThenName(employees));
        Collections.sort(employees);
        System.out.println("doğal sıralama: " + employees);
        Set<Employee> unique = new HashSet<>(List.of(new Employee("Ali", 700)));
        System.out.println("contains: " + unique.contains(new Employee("Ali", 700)));

        System.out.println("--- LruCache ---");
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.get("a");
        cache.put("c", 3);
        System.out.println("LruCache: " + cache);
    }
}

package generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo {

    private record Product(Long id, String name) implements Entity<Long> {
    }

    public static void main(String[] args) {
        System.out.println("--- Methods ---");
        System.out.println("firstOrNull: " + Methods.firstOrNull(List.of("go", "java")));
        System.out.println("firstOrNull(boş): " + Methods.firstOrNull(List.of()));

        String[] letters = { "a", "b", "c" };
        Methods.swap(letters, 0, 2);
        System.out.println("swap: " + Arrays.toString(letters));

        System.out.println("max(sayı): " + Methods.max(List.of(3, 9, 4)));
        System.out.println("max(metin): " + Methods.max(List.of("go", "rust", "java")));
        System.out.println("sum(Integer): " + Methods.sum(List.of(1, 2, 3)));
        System.out.println("sum(Double): " + Methods.sum(List.of(1.5, 2.5)));

        List<Number> numbers = new ArrayList<>();
        Methods.fill(numbers, 3);
        Methods.copy(numbers, List.of(4.5, 5.5));
        System.out.println("fill + copy: " + numbers);
        System.out.println("sameRuntimeClass: " + Methods.sameRuntimeClass());

        System.out.println("--- Pair ---");
        Pair<String, Integer> pair = new Pair<>("java", 25);
        System.out.println(pair + " -> " + pair.swapped());

        System.out.println("--- Repository ---");
        Repository<Product, Long> repository = new InMemoryRepository<>();
        repository.save(new Product(1L, "Kalem"));
        repository.save(new Product(2L, "Defter"));
        System.out.println("findById(1): " + repository.findById(1L));
        System.out.println("findById(9): " + repository.findById(9L));
        System.out.println("deleteById(1): " + repository.deleteById(1L));
        System.out.println("findAll: " + repository.findAll());
    }
}

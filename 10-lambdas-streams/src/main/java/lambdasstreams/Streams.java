package lambdasstreams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class Streams {

    public static List<String> namesInStock(List<Product> list) {
        return list.stream()
                .filter(p -> p.stock() > 0)
                .map(Product::name)
                .sorted()
                .toList();
    }

    public static long totalStockValue(List<Product> list) {
        return list.stream()
                .mapToLong(p -> p.price() * p.stock())
                .sum();
    }

    public static Optional<Product> mostExpensive(List<Product> list) {
        return list.stream().max(Comparator.comparingLong(Product::price));
    }

    public static Map<String, List<Product>> byCategory(List<Product> list) {
        return list.stream().collect(Collectors.groupingBy(Product::category));
    }

    public static Map<String, Double> averagePrice(List<Product> list) {
        return list.stream()
                .collect(Collectors.groupingBy(Product::category, Collectors.averagingLong(Product::price)));
    }

    public static Map<Boolean, Long> inStockCounts(List<Product> list) {
        return list.stream()
                .collect(Collectors.partitioningBy(p -> p.stock() > 0, Collectors.counting()));
    }

    public static List<String> allTags(List<List<String>> tags) {
        return tags.stream()
                .flatMap(List::stream)
                .distinct()
                .toList();
    }

    public static List<Integer> firstSquares(int n) {
        return Stream.iterate(1, i -> i + 1)
                .limit(n)
                .map(i -> i * i)
                .toList();
    }

    public static List<List<Integer>> batches(List<Integer> list, int size) {
        return list.stream()
                .gather(Gatherers.windowFixed(size))
                .toList();
    }
}

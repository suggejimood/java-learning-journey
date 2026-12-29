package lambdasstreams;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class Demo {

    public static void main(String[] args) {
        System.out.println("--- Lambdas ---");
        System.out.println("filter: " + Lambdas.filter(List.of(1, 2, 3, 4), n -> n > 2));
        System.out.println("compose(+1, *10)(4): " + Lambdas.compose(x -> x + 1, x -> x * 10).apply(4));

        Supplier<Integer> counter = Lambdas.counter();
        System.out.println("counter: " + counter.get() + ", " + counter.get() + ", " + counter.get());
        System.out.println("upperOrDefault: " + Lambdas.upperOrDefault(Optional.of("elif")));
        System.out.println("upperOrDefault(boş): " + Lambdas.upperOrDefault(Optional.empty()));

        System.out.println("--- Streams ---");
        List<Product> products = List.of(
                new Product("Kalem", "kırtasiye", 20, 100),
                new Product("Defter", "kırtasiye", 60, 0),
                new Product("Klavye", "elektronik", 900, 5),
                new Product("Fare", "elektronik", 500, 8));
        System.out.println("namesInStock: " + Streams.namesInStock(products));
        System.out.println("totalStockValue: " + Streams.totalStockValue(products));
        System.out.println("mostExpensive: " + Streams.mostExpensive(products));
        Streams.byCategory(products)
                .forEach((category, items) -> System.out.println("byCategory " + category + ": " + items.size()));
        System.out.println("averagePrice: " + Streams.averagePrice(products));
        System.out.println("inStockCounts: " + Streams.inStockCounts(products));
        System.out.println("allTags: " + Streams.allTags(List.of(List.of("go", "java"), List.of("java", "rust"))));
        System.out.println("firstSquares: " + Streams.firstSquares(5));
        System.out.println("batches: " + Streams.batches(List.of(1, 2, 3, 4, 5), 2));
    }
}

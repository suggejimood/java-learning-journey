package lambdasstreams;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Lambdas {

    public static <T> List<T> filter(List<T> list, Predicate<T> p) {
        List<T> result = new ArrayList<>();
        
        for (T item : list) {
            if (p.test(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static Function<Integer, Integer> compose(Function<Integer, Integer> f, Function<Integer, Integer> g) {
        return x -> g.apply(f.apply(x));
    }

    public static Supplier<Integer> counter() {
        int[] count = { 0 };
        return () -> ++count[0];
    }

    public static String upperOrDefault(Optional<String> name) {
        return name.map(n -> n.toUpperCase(Locale.of("tr"))).orElse("MİSAFİR");
    }
}

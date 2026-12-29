package interfacesenums;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class Enums {

    public enum Operation {

        ADD {
            @Override
            public int apply(int a, int b) {
                return a + b;
            }
        },
        SUBTRACT {
            @Override
            public int apply(int a, int b) {
                return a - b;
            }
        },
        MULTIPLY {
            @Override
            public int apply(int a, int b) {
                return a * b;
            }
        };

        public abstract int apply(int a, int b);
    }

    public static Optional<OrderStatus> parseStatus(String s) {
        try {
            return Optional.of(OrderStatus.valueOf(s.toUpperCase(Locale.ROOT)));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public static Map<OrderStatus, Integer> countByStatus(OrderStatus[] list) {
        Map<OrderStatus, Integer> counts = new EnumMap<>(OrderStatus.class);
        
        for (OrderStatus status : list) {
            counts.put(status, counts.getOrDefault(status, 0) + 1);
        }

        return counts;
    }
}

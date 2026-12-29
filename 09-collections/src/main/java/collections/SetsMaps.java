package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class SetsMaps {

    public static Set<Integer> intersection(Set<Integer> a, Set<Integer> b) {
        Set<Integer> result = new HashSet<>(a);
        result.retainAll(b);

        return result;
    }

    public static List<String> uniqueInOrder(List<String> list) {
        return new ArrayList<>(new LinkedHashSet<>(list));
    }

    public static Map<String, Integer> wordCount(String text) {
        Map<String, Integer> counts = new TreeMap<>();

        for (String word : text.toLowerCase(Locale.ROOT).split("\\s+")) {
            if (!word.isEmpty()) {
                counts.merge(word, 1, Integer::sum);
            }
        }

        return counts;
    }

    public static Map<Character, List<String>> groupByFirstLetter(List<String> words) {
        Map<Character, List<String>> groups = new TreeMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                groups.computeIfAbsent(word.charAt(0), _ -> new ArrayList<>()).add(word);
            }
        }
        
        return groups;
    }
}

package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Lists {

    public static List<Integer> removeEvens(List<Integer> list) {
        List<Integer> result = new ArrayList<>(list);
        result.removeIf(n -> n % 2 == 0);
        return result;
    }

    public static List<Integer> evensWithIterator(List<Integer> list) {
        List<Integer> result = new ArrayList<>(list);
        Iterator<Integer> iterator = result.iterator();

        while (iterator.hasNext()) {
            if (iterator.next() % 2 != 0) {
                iterator.remove();
            }
        }
        
        return result;
    }

    public static List<String> reversedCopy(List<String> list) {
        return new ArrayList<>(list.reversed());
    }
}

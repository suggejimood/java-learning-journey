package exceptions;

import java.util.ArrayList;
import java.util.List;

public class Resources {

    private static class FailingResource implements AutoCloseable {

        @Override
        public void close() {
            throw new IllegalStateException("close hatası");
        }
    }

    public static List<String> closeOrder() {
        List<String> log = new ArrayList<>();
        
        try (Resource _ = new Resource("A", log); Resource _ = new Resource("B", log)) {
            log.add("gövde");
        }

        return log;
    }

    public static int suppressedCount() {
        try (FailingResource _ = new FailingResource()) {
            throw new IllegalArgumentException("gövde hatası");
        } catch (IllegalArgumentException e) {
            return e.getSuppressed().length;
        }
    }
}

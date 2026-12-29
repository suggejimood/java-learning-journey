package exceptions;

import java.util.List;

public class Resource implements AutoCloseable {

    private final String name;
    private final List<String> log;

    public Resource(String name, List<String> log) {
        this.name = name;
        this.log = log;
        
        log.add(name + " açıldı");
    }

    @Override
    public void close() {
        log.add(name + " kapandı");
    }
}

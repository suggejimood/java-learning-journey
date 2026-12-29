package greeter.tr;

import greeter.api.Greeter;

public class TurkishGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Merhaba " + name;
    }
}

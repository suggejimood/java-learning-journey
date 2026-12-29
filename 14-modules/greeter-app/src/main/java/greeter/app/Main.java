package greeter.app;

import greeter.api.Greeter;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class Main {

    public static List<String> greetAll(String name) {
        List<String> messages = new ArrayList<>();
        
        for (Greeter greeter : ServiceLoader.load(Greeter.class)) {
            messages.add(greeter.greet(name));
        }

        return messages;
    }

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "Java";
        Greeter english = n -> "Hello " + n;

        System.out.println("requires: " + english.greet(name));
        System.out.println("ServiceLoader: " + greetAll(name));
    }
}

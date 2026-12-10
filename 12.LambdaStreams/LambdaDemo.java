import java.util.Arrays;
import java.util.List;

// A functional interface has exactly one abstract method,
// so it can be implemented with a lambda expression.
@FunctionalInterface
interface Greet {
    String greet(String who);
}

public class LambdaDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aarav", "Diya", "Kabir", "Ananya");

        // Lambda as a short anonymous function
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(name -> System.out.println("Name: " + name));

        // Lambda assigned to a functional interface
        Greet greeter = (who) -> "Hello, " + who + "!";
        System.out.println(greeter.greet("Java"));
    }
}

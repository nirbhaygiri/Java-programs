import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(7);
        numbers.add(19);
        numbers.add(3);

        System.out.println("Before sort: " + numbers);

        Collections.sort(numbers);
        System.out.println("After sort: " + numbers);

        Collections.reverse(numbers);
        System.out.println("After reverse: " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
    }
}

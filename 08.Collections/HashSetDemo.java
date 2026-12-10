import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20); // duplicate - ignored by Set

        System.out.println("Set (duplicates removed): " + numbers);
        System.out.println("Contains 20? " + numbers.contains(20));
        System.out.println("Contains 99? " + numbers.contains(99));
        System.out.println("Size: " + numbers.size());
    }
}

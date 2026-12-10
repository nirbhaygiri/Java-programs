import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 12, 8, 21, 3, 16);

        // filter -> map -> sorted -> collect
        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0) // keep even numbers
                .map(n -> n * 2)          // double them
                .sorted()                 // sort ascending
                .collect(Collectors.toList());

        System.out.println("Original: " + numbers);
        System.out.println("Processed: " + result);

        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum: " + sum);
    }
}

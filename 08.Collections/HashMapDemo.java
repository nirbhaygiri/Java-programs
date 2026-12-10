import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        String text = "java is fun and java is easy";

        // Count how often each word appears
        Map<String, Integer> frequency = new HashMap<>();
        for (String word : text.split(" ")) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word frequencies: " + frequency);
        System.out.println("Count of 'java': " + frequency.get("java"));
        System.out.println("Count of 'python': " + frequency.get("python"));
    }
}

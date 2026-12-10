import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add(1, "Orange"); // insert at a specific index

        System.out.println("List: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("First: " + fruits.get(0));

        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);

        System.out.print("Iterate: ");
        for (String f : fruits) {
            System.out.print(f + " ");
        }
        System.out.println();
    }
}

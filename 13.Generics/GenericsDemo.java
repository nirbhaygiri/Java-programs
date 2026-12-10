// A generic class: T is a type parameter
class Box<T> {
    private T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

public class GenericsDemo {

    // A generic method that works with any element type
    static <T> void printArray(T[] arr) {
        for (T item : arr) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Box<String> textBox = new Box<>();
        textBox.set("Hello Generics");
        System.out.println("String box: " + textBox.get());

        Box<Integer> numberBox = new Box<>();
        numberBox.set(42);
        System.out.println("Integer box: " + numberBox.get());

        printArray(new Integer[]{1, 2, 3});
        printArray(new String[]{"a", "b", "c"});
    }
}

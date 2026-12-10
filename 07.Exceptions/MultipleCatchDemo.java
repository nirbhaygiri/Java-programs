public class MultipleCatchDemo {

    static int getElement(int[] arr, int index) {
        return arr[index];
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        // Different exceptions can be caught separately
        try {
            System.out.println("Element: " + getElement(numbers, 5));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index error: " + e.getMessage());
        }

        try {
            int n = Integer.parseInt("abc");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Parse error: " + e.getMessage());
        }

        // The program keeps running after handled exceptions
        System.out.println("Program continues after errors.");
    }
}

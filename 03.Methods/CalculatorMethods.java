import java.util.Scanner;

public class CalculatorMethods {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            // Throwing an exception is better than returning a fake value (0),
            // because the caller can then handle the error properly.
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: " + add(a, b));
        System.out.println("Subtraction: " + subtract(a, b));
        System.out.println("Multiplication: " + multiply(a, b));

        try {
            System.out.println("Division: " + divide(a, b));
        } catch (IllegalArgumentException e) {
            System.out.println("Division skipped: " + e.getMessage());
        }
        sc.close();
    }
}

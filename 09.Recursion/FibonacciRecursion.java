public class FibonacciRecursion {

    static int fibonacci(int n) {
        if (n <= 0) return 0; // base cases
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2); // recursive case
    }

    public static void main(String[] args) {
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}

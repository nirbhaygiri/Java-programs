class FactorialUsingMethod {
    static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }

        // long can hold factorial up to 20! (21! overflows)
        long f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    public static void main(String[] args) {
        System.out.println("Factorial = " + factorial(5));
    }
}

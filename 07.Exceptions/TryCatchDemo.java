import java.util.Scanner;

public class TryCatchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        try {
            int n = sc.nextInt();
            int result = 100 / n;
            System.out.println("100 / " + n + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input: please enter a whole number.");
        } finally {
            System.out.println("This block always runs.");
            sc.close();
        }
    }
}

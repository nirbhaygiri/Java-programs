import java.util.Scanner;

public class ReverseString {

    public static String reverse(String str) {
        // StringBuilder avoids the O(n^2) cost of repeated string concatenation
        StringBuilder rev = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            rev.append(str.charAt(i));
        }
        return rev.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.nextLine();

        System.out.println("Reversed: " + reverse(input));
        sc.close();
    }
}

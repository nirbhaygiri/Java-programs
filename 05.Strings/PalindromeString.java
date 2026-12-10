import java.util.Scanner;

public class PalindromeString {

    // Keeps only letters and digits, and converts to lower case,
    // so phrases like "nurses run" or "Madam, I'm Adam" work correctly.
    public static boolean isPalindrome(String str) {
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        StringBuilder rev = new StringBuilder();
        for (int i = cleaned.length() - 1; i >= 0; i--) {
            rev.append(cleaned.charAt(i));
        }

        return cleaned.contentEquals(rev);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.nextLine();

        if (isPalindrome(input))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
        sc.close();
    }
}

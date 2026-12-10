class PalindromeNumber {
    static boolean isPalindrome(int n) {
        // Negative numbers are never palindromes (e.g. -121)
        if (n < 0) {
            return false;
        }

        int original = n, rev = 0;

        while (n != 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }

        return original == rev;
    }

    public static void main(String[] args) {
        if (isPalindrome(121))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}

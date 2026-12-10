public class RemoveDuplicates {

    public static String removeDuplicates(String str) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // indexOf scans the characters we have kept so far
            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String str = "programming";

        System.out.println("After removing duplicates: " + removeDuplicates(str));
    }
}

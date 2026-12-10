public class SecondLargest {

    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must contain at least 2 elements");
        }

        int largest = arr[0];
        int second = Integer.MIN_VALUE;
        boolean hasSecond = false;

        for (int i = 1; i < arr.length; i++) {
            int num = arr[i];

            if (num > largest) {
                second = largest;
                largest = num;
                hasSecond = true;
            } else if (num != largest && (!hasSecond || num > second)) {
                second = num;
                hasSecond = true;
            }
        }

        if (!hasSecond) {
            throw new IllegalStateException("No second largest element (all elements are equal)");
        }
        return second;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 45, 30, 45};

        try {
            System.out.println("Second Largest: " + findSecondLargest(arr));
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

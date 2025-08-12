public class EqualSum {

    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 2, 5, 4};
        calculateSum(arr);
    }

    public static void calculateSum(int[] arr) {
        for (int i = arr.length - 2; i >= 1; i--) { // fixed boundary
            int leftSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum += arr[j];
            }

            int rightSum = 0;
            for (int k = i + 1; k < arr.length; k++) {
                rightSum += arr[k];
            }

            if (leftSum == rightSum) {
                System.out.println("Equal sum at index: " + i);
                return;
            }
        }

        System.out.println("No index found with equal left and right sums.");
    }
}

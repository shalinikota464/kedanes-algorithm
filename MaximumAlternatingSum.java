public class MaximumAlternatingSum {
    public static void main(String[] args) {
        int[] arr = {4, -2, 3, -5, 6};

        int maxSum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if ((arr[i] > 0 && arr[i - 1] < 0) ||
                (arr[i] < 0 && arr[i - 1] > 0)) {

                currentSum += arr[i];
            } else {
                currentSum = arr[i];
            }

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum alternating sum: " + maxSum);
    }
}
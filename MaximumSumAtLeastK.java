public class MaximumSumAtLeastK {
    public static void main(String[] args) {
        int[] arr = {1, 2, -3, 4, 5};
        int k = 2;

        int n = arr.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        int[] kadane = new int[n];
        kadane[0] = arr[0];

        for (int i = 1; i < n; i++) {
            kadane[i] = Math.max(arr[i], kadane[i - 1] + arr[i]);
        }

        int minPrefix = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = k; i <= n; i++) {
            minPrefix = Math.min(minPrefix, prefix[i - k]);

            int sum = prefix[i] - minPrefix;
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum sum: " + maxSum);
    }
}
public class MaximumSumTwoDifferentLengths {
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 3, 4, -2, 5};

        int k = 2;
        int l = 3;

        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= n - k; i++) {
            int sum1 = 0;

            for (int j = i; j < i + k; j++) {
                sum1 += arr[j];
            }

            for (int x = 0; x <= n - l; x++) {
                if (x + l <= i || x >= i + k) {
                    int sum2 = 0;

                    for (int y = x; y < x + l; y++) {
                        sum2 += arr[y];
                    }

                    maxSum = Math.max(maxSum, sum1 + sum2);
                }
            }
        }

        System.out.println("Maximum sum: " + maxSum);
    }
}
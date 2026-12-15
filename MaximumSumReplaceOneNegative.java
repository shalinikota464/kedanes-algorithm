public class MaximumSumReplaceOneNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, 5};

        int noChange = 0;
        int oneChange = Integer.MIN_VALUE;
        int maxSum = Integer.MIN_VALUE;

        for (int num : arr) {
            int newOneChange = Math.max(
                    noChange,
                    oneChange + num
            );

            int newNoChange = Math.max(
                    num,
                    noChange + num
            );

            oneChange = Math.max(
                    newOneChange,
                    noChange
            );

            noChange = newNoChange;

            maxSum = Math.max(maxSum,
                    Math.max(noChange, oneChange));
        }

        System.out.println("Maximum sum: " + maxSum);
    }
}
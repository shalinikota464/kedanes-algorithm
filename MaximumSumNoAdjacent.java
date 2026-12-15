public class MaximumSumNoAdjacent {
    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10, 12};

        int include = 0;
        int exclude = 0;

        for (int num : arr) {
            int newInclude = exclude + num;
            int newExclude = Math.max(include, exclude);

            include = newInclude;
            exclude = newExclude;
        }

        System.out.println("Maximum sum: " +
                Math.max(include, exclude));
    }
}
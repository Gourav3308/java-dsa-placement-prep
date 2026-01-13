class PrefixSumSubArrays {

    public static void printSum(int arr2[]) {

        int currSum = 0, maxSum = Integer.MIN_VALUE;

        // Step 1: Create prefix array
        int prefix[] = new int[arr2.length];
        prefix[0] = arr2[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr2[i];
        }

        // Step 2: Find max subarray sum using prefix array
        for (int i = 0; i < arr2.length; i++) {
            int start = i;
            for (int j = i; j < arr2.length; j++) {
                int end = j;

                // prefix formula
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

                if (currSum > maxSum) {
                    maxSum = currSum;
                }
            }
        }

        System.out.println("Max Sub Array Sum is: " + maxSum);
    }

    public static void main(String[] args) {
        int arr[] = {9, -8, 10, 7, -1, 3};
        printSum(arr);
    }
}

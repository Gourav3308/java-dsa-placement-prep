class printSubArraysSums {

    public static void print(int arr2[]) {

        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr2.length; i++) {
            int start = i;

            for (int j = i; j < arr2.length; j++) {
                int end = j;

                currSum = 0;
                for (int k = start; k <= end; k++) {
                    currSum = currSum + arr2[k];
                    System.out.println(currSum);
                }

                if (currSum > maxSum) {
                    maxSum = currSum;
                }
                System.out.println();
            }
            System.out.println();
        }

        System.out.println("Max sum is " + maxSum);
    }

    public static void main(String[] args) {
        int arr[] = { 9, 6, 10, 18, 60 };
        print(arr);
    }
}

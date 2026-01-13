import java.util.*;

class FractionalKnapsack {
    public static void main(String[] args) {

        int weight[] = {10, 40, 30};
        int value[]  = {100, 120, 240};
        int capacity = 50;

        Double ratio[][] = new Double[value.length][2];

        for (int i = 0; i < value.length; i++) {
            ratio[i][0] = (double) i; 
            ratio[i][1] = (double) value[i] / weight[i];
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int max = 0;

        for (int i = ratio.length - 1; i >= 0; i--) {
            int idx = ratio[i][0].intValue();

            if (capacity >= weight[idx]) {
                max += value[idx];
                capacity -= weight[idx];
            } else {
                max += (int)(ratio[i][1] * capacity);
                capacity = 0;
                break;
            }
        }

        System.out.println("Maximum value = " + max);
    }
}
s
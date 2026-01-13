import java.util.*;
class ActivityMaxUnsorted {
    public static void main(String[] args){

        int str[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        ArrayList<Integer> a = new ArrayList<>();

        int Activity[][] = new int[str.length][3];

        for(int i=0;i<str.length;i++){
            Activity[i][0] = i;
            Activity[i][1] = str[i];
            Activity[i][2] = end[i];
        }

       
        Arrays.sort(Activity, Comparator.comparingInt(o -> o[2]));

        int max = 1;
        a.add(Activity[0][0]);
        int lastEnd = Activity[0][2];

        for(int i=1;i<Activity.length;i++){
            if(Activity[i][1] >= lastEnd){
                max++;
                a.add(Activity[i][0]);   
                lastEnd = Activity[i][2];
            }
        }

        System.out.println("Max activity is " + max);
        for(int i : a){
            System.out.print("A" + i + " ");
        }
    }
}

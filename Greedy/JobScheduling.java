import java.util.*;

class JobScheduling {

    static class Job {
        int id;
        int deadline;
        int profit;

        Job(int i, int d, int p) {
            this.id = i;
            this.deadline = d;
            this.profit = p;
        }
    }

    public static void main(String[] args) {

        int jobs[][] = {
            {1, 4, 20},
            {2, 1, 10},
            {3, 1, 40},
            {4, 1, 30}
        };

        ArrayList<Job> jobList = new ArrayList<>();

        for (int i = 0; i < jobs.length; i++) {
            jobList.add(new Job(
                jobs[i][0],
                jobs[i][1],
                jobs[i][2]
            ));
        }

        ArrayList<Integer> a = new ArrayList<>();

        
        jobList.sort((obj1, obj2) -> obj2.profit - obj1.profit);

        int maxjobs = 0;
        int time = 0; 

        for (int i = 0; i < jobList.size(); i++) {

            if (jobList.get(i).deadline > time) {
                a.add(jobList.get(i).id);  
                maxjobs++;
                time++;             }
        }

        System.out.println("Max job no is " + maxjobs);

        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}

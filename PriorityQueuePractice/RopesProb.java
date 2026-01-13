import java.util.*;
class RopesProb{

public static void main(String[] args){

PriorityQueue<Integer> pq = new PriorityQueue<>();

int [] ropes={6,3,7,4,1,5};

for(int i=0;i<ropes.length;i++){
  pq.add(ropes[i]);
}

int ans=0;
while(pq.size()>1){

int first= pq.poll();
int second=pq.poll();

int newrope = first+second;
ans=ans+newrope;
pq.add(newrope);
}

System.out.print("Min cost of ropes "+ ans);
}
}
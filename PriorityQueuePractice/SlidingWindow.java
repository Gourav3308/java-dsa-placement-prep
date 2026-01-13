import java.util.*;
class SlidingWindow{

static class Pairs implements Comparable<Pairs>{
int val;
int idx;

Pairs(int val, int idx){
this.val=val;
this.idx=idx;
}

@Override
public int compareTo(Pairs p2){
  return p2.val-this.val;
}

}
public static void main(String[] args){

PriorityQueue<Pairs> pq= new PriorityQueue<>();

int arr[]={1,6,4,-4,2,-1,8,5};
int k=3;

int n= arr.length;
int result[]= new int[n-k+1];

for(int i=0;i<k;i++){
   pq.add(new Pairs(arr[i],i));
}

int i=0;
result[i++]=pq.peek().val;

for (int j = k; j < n; j++) {
            pq.add(new Pairs(arr[j], j));

           
            while (pq.peek().idx <= j - k) {
                pq.poll();
            }

            result[i++] = pq.peek().val;
        }

        System.out.println(Arrays.toString(result));

}
}
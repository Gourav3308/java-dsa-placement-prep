import java.util.*;
class CarsProb{

static class Points implements Comparable<Points>{

int x;
int y;
int distsq;
int idx;

Points(int x, int y, int distsq, int idx){
this.x=x;
this.y=y;
this.distsq=distsq;
this.idx=idx;
}

@Override
public int compareTo(Points p2){
 return this.distsq-p2.distsq;
}

}

public static void main(String[] args){

int points[][]={{3,3},{5,-1},{-2,4}};
int k=2;

PriorityQueue<Points> pq= new PriorityQueue<>();

for(int i=0;i<points.length;i++){
 
  int distsq = points[i][0]*points[i][0] + points[i][1]*points[i][1];
  pq.add(new Points(points[i][0],points[i][1],distsq,i));
}

for(int i=0;i<k;i++){
  System.out.println("C"+pq.peek().idx);
  pq.remove();
}

}
}
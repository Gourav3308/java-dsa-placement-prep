import java.util.*;
class ChocolaProb{
public static void main(String[] args){

int n=4, m=6;
Integer costvert[]={2,1,3,1,4};
Integer costhor[]= {4,1,2};

Arrays.sort(costvert,Collections.reverseOrder());
Arrays.sort(costhor,Collections.reverseOrder());

int v=0, h=0, vp=1,hp=1;
int cost=0;

while(v< costvert.length && h< costhor.length){
    
     if(costvert[v]<= costhor[h]){
     cost=cost+costhor[h]*vp;
     h++;
     hp++;
     }
    
    else{
     cost=cost+costvert[v]*hp;
     v++;
     vp++;
       }
  }

while(v<costvert.length){
  cost=cost+costvert[v]*hp;
     v++;
     vp++;
}

while(h<costhor.length){
     cost=cost+costhor[h]*vp;
     h++;
     hp++;
  }

System.out.println("Total Min cost is "+cost);
}
}
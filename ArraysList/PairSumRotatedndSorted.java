import java.util.*;
class PairSumRotatedndSorted{

public static boolean isSum(ArrayList<Integer> list, int tar){

int n=list.size();
int bp=-1;
for(int i=0;i<list.size()-1;i++){
   if(list.get(i)>list.get(i+1)){
      bp=i;
      break;
    }
 }

int lp=bp+1;
int rp=bp;

while(lp!=rp){
   if(list.get(lp)+list.get(rp)==tar)
   return true;

   if(list.get(lp)+list.get(rp)<=tar){
       lp=(lp+1)%n;
    }
   else{
        rp=(n+rp-1)%n;
     }
 }

return false;
}

public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(6);
list.add(7);
list.add(8);
list.add(1);
list.add(2);
list.add(3);
list.add(4);
list.add(5);

System.out.println(isSum(list,12));
}
}
import java.util.*;
class WaterContainerOptimize{

public static int waterContain(ArrayList<Integer> list){

int left=0, right=list.size()-1,max=0;

while(left<right){
   
  int weight= right-left;
  int ht= Math.min(list.get(left), list.get(right));
  int currwater=weight*ht;
  max=Math.max(currwater,max);

  if(list.get(left)<list.get(right)){
     left++;
   }
  else{
     right--;
   }
 }

return max;

}

public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(3);
list.add(8);
list.add(5);
list.add(7);
list.add(6);
list.add(5);
list.add(2);
list.add(4);

System.out.println(waterContain(list));
}
}
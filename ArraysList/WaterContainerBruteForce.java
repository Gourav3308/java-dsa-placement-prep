import java.util.*;
class WaterContainerBruteForce{

public static int waterContain(ArrayList<Integer> list){

int max=0;
for(int i=0;i<list.size();i++){
    for(int j=i+1;j<list.size();j++){
      int ht= Math.min(list.get(i), list.get(j));
      int weight= j-i;
      int watercontain=ht*weight;
      max=Math.max(max,watercontain);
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
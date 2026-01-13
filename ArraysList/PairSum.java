import java.util.*;
class PairSum{

public static boolean isSum(ArrayList<Integer> list, int tar){

int lef=0;
int rig=list.size()-1;

while(lef!=rig){

if(list.get(lef)+list.get(rig)==tar)
return true;

if(list.get(lef)+list.get(rig)<=tar){
  lef++;
 }
else{
  rig--;
 }

}
return false;
}

public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(1);
list.add(2);
list.add(3);
list.add(4);
list.add(5);
list.add(6);
list.add(7);
list.add(8);

System.out.println(isSum(list,30));
}
}
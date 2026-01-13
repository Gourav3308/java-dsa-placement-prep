import java.util.*;
class MaxOfArrays{
public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(10);
list.add(25);
list.add(15);
list.add(26);
list.add(19);

int max = Integer.MIN_VALUE;
for(int i=0;i<list.size();i++){
     if(max<list.get(i)){
       max=list.get(i);
    }
 }

System.out.println("Max value is "+max);
}
}
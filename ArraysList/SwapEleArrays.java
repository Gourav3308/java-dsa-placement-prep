import java.util.*;
class SwapEleArrays{

public static void swap(ArrayList<Integer>list, int idx1, int idx2){

int temp = list.get(idx1);
list.set(idx1, list.get(idx2));
list.set(idx2, temp);

}

public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(10);
list.add(25);
list.add(15);
list.add(26);
list.add(19);

System.out.println(list);
swap(list,1,3);
System.out.println(list);

}
}
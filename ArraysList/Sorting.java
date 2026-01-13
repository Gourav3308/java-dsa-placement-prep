import java.util.*;
class Sorting{

public static void main(String[] args){

ArrayList<Integer> list=new ArrayList<>();
list.add(10);
list.add(25);
list.add(15);
list.add(26);
list.add(19);

System.out.println(list);
Collections.sort(list);
System.out.println(list);
Collections.sort(list, Collections.reverseOrder());
System.out.println(list);

}
}
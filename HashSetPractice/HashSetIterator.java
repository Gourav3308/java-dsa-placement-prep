import java.util.*;
class HashSetIterator{

public static void main(String[] args){

HashSet<Integer> hs = new HashSet<>();

hs.add(2);
hs.add(9);
hs.add(7);
hs.add(7);

//Iterator i = hs.iterator();

//while(i.hasNext()){
//System.out.println(i.next());
//}

for(int i : hs){
System.out.println(i);
}

}
}
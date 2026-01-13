import java.util.*;
class LinkedHashSetPrac{

public static void main(String[] args){

LinkedHashSet<String> lhs= new LinkedHashSet<>();

lhs.add("Bihar");
lhs.add("Odisha");
lhs.add("Rajasthan");

System.out.println(lhs);

TreeSet<String> ts = new TreeSet<>();
ts.add("Bihar");
ts.add("Rajasthan");
ts.add("Odisha");


System.out.println(ts);
}
}
import java.util.*;
class HashMapIteration{

public static void main(String[] args){

HashMap<String, Integer> hp = new HashMap<>();

hp.put("Gourav", 100);
hp.put("Sonu", 102);
hp.put("Rohan", 170);
hp.put("Sohan", 130);
hp.put("Mohan", 160);



for(String i : hp.keySet()){
 System.out.println(i+" -> "+hp.get(i));
}


}
}
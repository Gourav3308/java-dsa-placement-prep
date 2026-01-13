import java.util.*;

class ItenaryTickets{

public static String reverse(HashMap<String, String> map){

HashMap<String, String> rev = new HashMap<>();

for(String i : map.keySet()){
   rev.put(map.get(i),i);
}

for(String key : map.keySet()){

    if(!rev.containsKey(key)){
         return key;
    }
}

return null;
}


public static void main(String[] args){

HashMap<String, String> map= new HashMap<>();

map.put("Chennai","Bengaluru");
map.put("Mumbai","Delhi");
map.put("Goa","Chennai");
map.put("Delhi","Goa");

String start= reverse(map);
System.out.print(start);


for(String key : map.keySet()){
    System.out.print("->"+ map.get(start));
    start=map.get(start);
}


}
}
import java.util.*;

class CountDistinct{

public static void main(String[] args){

int arr[]={1,6,3,6,7,8,1,3,6,8};

HashSet<Integer> hs = new HashSet<>();

for(int i=0;i<arr.length;i++){
  hs.add(arr[i]);
}

System.out.println(hs.size());

}
}
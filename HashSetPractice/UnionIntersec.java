import java.util.*;

class UnionIntersec{

public static void main(String[] args){

int arr1[]={1,5,6};
int arr2[]={7,6,8,0,5,2};

HashSet<Integer> set = new HashSet<>();

for(int i=0;i<arr1.length;i++){
  set.add(arr1[i]);
}

for(int i=0;i<arr2.length;i++){
  set.add(arr2[i]);
}

System.out.println("Union is "+ set.size()+" ,--> "+set);

set.clear();

for(int i=0;i<arr1.length;i++){
  set.add(arr1[i]);
}

int count=0;

for(int i=0;i<arr2.length;i++){

    if(set.contains(arr2[i])){
      count++;
      System.out.println("Intersection elements are "+arr2[i]);
      set.remove(arr2[i]);
    }
}

System.out.println("Intersection count is  "+count);

}
}
import java.util.*;
class MajorityEle{

public static void main(String[] args){

int arr[]={2,3,2,4,3,6,3,2,4,3};

HashMap<Integer, Integer> hp= new HashMap<>();

for(int i=0;i<arr.length;i++){
  hp.put(arr[i], hp.getOrDefault(arr[i],0)+1);
}

for(int I : hp.keySet()){
  if(hp.get(I)>arr.length/3){
   System.out.print(I);
  }
}

}
}
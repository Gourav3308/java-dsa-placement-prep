import java.util.*;
class StockSpan{

public static void stockSpan(int arr[]){

Stack<Integer> s= new Stack<>();
int n= arr.length;
int span[]=new int[n];

for(int i=0;i<n;i++){
     
    while(s.size()>0 && arr[s.peek()]<=arr[i]){
        s.pop();
     }

if(s.isEmpty()){
      span[i]= i+1;
    }
else{
      span[i]=i-s.peek();
    }

s.push(i);

  }

for(int i : span){
   System.out.print(i+" ");
  }
}

public static void main(String[] args){
int arr[]={7,5,6,8,9,2,10};
stockSpan(arr);

}
}
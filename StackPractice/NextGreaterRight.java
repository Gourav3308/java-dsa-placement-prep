import java.util.*;
class NextGreaterRight{
public static void main(String[] args){

Stack<Integer> s= new Stack<>();
int arr[]={6,7,3,4,8,2};

int greater[]= new int[arr.length];

for(int i=arr.length-1;i>=0;i--){

    while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
          s.pop();
      }

if(s.isEmpty()){
     greater[i]=-1;
    }
else{
    greater[i]=arr[s.peek()];
    }

s.push(i);
  }

for(int i : greater){
    System.out.print(i+" ");
  }
}
}
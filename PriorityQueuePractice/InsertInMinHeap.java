import java.util.*;

class HeapOperations{

static class Heap{

ArrayList<Integer> arr= new ArrayList<>();

public static void add(int data){

arr.add(data);

int childidx=arr.size()-1;
int parentidx= (childidx-1)/2;

while(childidx>0){

if(arr.get(childidx) < arr.get(parentidx)){
  int temp = arr.get(childidx);
  arr.set(childidx, arr.get(parentidx));
  arr.set(parentidx,temp);

  childidx=parentidx;
  parentidx=(childidx-1)/2;
      
        }

else{
     break;
      }

   }
}

public static int peek(){
return arr.get(0);
}

public static void heapify(int i){

int minidx=i;
int leftidx=2*i+1;
int rightidx=2*i+2;

if(leftidx< arr.size() && arr.get(leftidx)< arr.get(minidx)){
   minidx=leftidx;
  }

if(rightidx<arr.size() && arr.get(rightidx)< arr.get(minidx)){
  minidx=rightidx;
  }

if(minidx!=i){

int temp=arr.get(i);
arr.set(i,arr.get(minidx));
arr.set(minidx, temp);
heapify(minidx);
}

}

public static int remove(){

int data=arr.get(0);

int temp=arr.get(0);
arr.set(0,arr.get(arr.size()-1));
arr.set(arr.size()-1, temp);

arr.remove(arr.size()-1);

heapify(0);

return data;
}

}

public static boolean isEmpty(){

 return arr.size()==0;
}

public static void main(String[] args){

Heap hp= new Heap();

hp.add(10);
hp.add(15);
hp.add(20);
hp.add(18);
hp.add(25);

while(!hp.isEmpty()){
System.out.println(hp.peek());
hp.remove();
}

}
}
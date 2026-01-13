import java.util.*;
class HeapSort{

public static void heapify(int [] arr, int i, int heapsize){

int maxidx=i;
int leftidx=2*i+1;
int rightidx=2*i+2;

if(leftidx < heapsize && arr[leftidx] > arr[maxidx]){
  maxidx=leftidx;
}

if(rightidx < heapsize && arr[rightidx] > arr[maxidx]){
  maxidx=rightidx;
}

if(maxidx!=i){
  int temp=arr[i];
  arr[i]=arr[maxidx];
  arr[maxidx]=temp;

  heapify(arr,maxidx,heapsize);
}

}

public static void heapsort(int [] arr){

int n= arr.length;
for(int i=n/2-1;i>=0;i--){
  heapify(arr,i,n);
}

for(int i=n-1;i>0;i--){
  int temp=arr[0];
  arr[0]=arr[i];
  arr[i]= temp;

  heapify(arr,0,i);
}

}

public static void main(String[] args){

int arr[]={3,1,8,5,7,2};
heapsort(arr);

for(int i : arr){
  System.out.print(i+" ");
}

}
}
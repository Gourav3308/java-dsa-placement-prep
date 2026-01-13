class PrintMinusTwo{

public static void backtrack(int arr[], int idx, int val){

if(idx==arr.length){
print(arr);
return;
}

arr[idx]=val;
backtrack(arr, idx+1,val+1);

arr[idx]=val-2;
}

public static void print(int arr[]){
for(int ele : arr){
  System.out.print(ele+" ");
}
}


public static void main(String[] args){
int arr[]=new int[5];
backtrack(arr,0,1);
System.out.println();
print(arr);
}
}
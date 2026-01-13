class SelectionSorting{

public static void sort(int arr2[]){
for(int i=0;i<arr2.length-1;i++){
int minValue=i;
for(int j=i+1;j<arr2.length-1;j++){
  if(arr2[minValue]>arr2[j]){
   minValue=j;
}
}
int temp= arr2[minValue];
arr2[minValue]= arr2[i];
arr2[i]=temp;
}

for(int i : arr2){
System.out.print(i+" ");
}
}

public static void main(String[] args){
int arr[]={3,8,1,5,10,7,6,12};
sort(arr);
}
}
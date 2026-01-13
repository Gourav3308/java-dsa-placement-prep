class BubbleSorting{

public static void sort(int arr2[]){

for(int i=0;i<arr2.length-1;i++){
boolean isSorted=false;

for(int j=0;j<arr2.length-i-1;j++){
if(arr2[j]>arr2[j+1]){
int temp=arr2[j+1];
arr2[j+1]=arr2[j];
arr2[j]=temp;
isSorted=true;
}
}
if(isSorted==false){
break;
}
}
for(int i : arr2){
System.out.print(i+ " ");
}
}

public static void main(String[] args){
int arr[]={9,10,8,37,0,4,15};
sort(arr);
}
}
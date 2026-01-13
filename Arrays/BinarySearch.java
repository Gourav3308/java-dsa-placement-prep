import java.util.*;
class BinarySearch{

public static int Bs(int arr2[], int value){
int start=0, end= arr2.length-1;
while(start<=end){
int mid = (start + end)/2;

if(value==arr2[mid]){
return mid;
}
if(value > arr2[mid]){
start= mid+1;
}
else{
end= mid-1;
}
}
return -1;
}

public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter the size of array");
int size = sc.nextInt();
System.out.println("Enter arrays");
int arr[]= new int[size];

for(int i=0;i<arr.length;i++){
arr[i] = sc.nextInt();
}

for(int i : arr){
System.out.print(i+ " ");
}
System.out.println();
System.out.println("Enter the element of array to search");
int key = sc.nextInt();
int no=Bs(arr, key);
System.out.println("No is at index "+ no);
}
}
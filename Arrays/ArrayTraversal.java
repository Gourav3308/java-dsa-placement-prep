import java.util.*;
class ArrayTraversal{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter size of array");

int size = sc.nextInt();

System.out.println("Enter array elements");
int arr[] = new int[size];

for(int i=0;i<arr.length;i++){
arr[i] = sc.nextInt();
}

for(int element : arr){
System.out.print(element+ " ");
}
}
}
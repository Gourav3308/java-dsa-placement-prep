import java.util.*;
class LargestElementOfArray{

public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter size of array");
int size = sc.nextInt();

System.out.println("Enter array elements");

int [] arr = new int [size];

for(int i = 0; i<arr.length;i++){
arr[i] = sc.nextInt();
}

System.out.println("Array elements");
for(int element : arr){
System.out.println(element);
}

int max= arr[0];
for(int i =0;i<arr.length;i++){
if(arr[i] >= max){
max = arr[i];
}
}

System.out.println("Largest elements is :" + max);

}
} 
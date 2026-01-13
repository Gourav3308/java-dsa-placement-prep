import java.util.*;
class SumOfAllElementOfArrays{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter size of arrays");
int size = sc.nextInt();

System.out.println("Enter arrays elements");
int arr[] = new int[size];

for(int i =0 ;i<arr.length;i++){
arr[i] = sc.nextInt();
}

for(int element : arr){
System.out.println(element);
}


int sum =0;

for(int i=0;i<arr.length;i++){
sum = sum + arr[i];
}

System.out.println("Sum is : "+ sum);
}
}
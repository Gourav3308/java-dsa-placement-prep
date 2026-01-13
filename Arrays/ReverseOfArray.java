import java.util.*;
class ReverseOfArray{

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.println("Enter the size of array");
int size = sc.nextInt();

System.out.println("Enter arrays elements");
int arr[] = new int [size];

for(int i=0;i<arr.length;i++){
arr[i] = sc.nextInt();
}

System.out.println("Original Arrays are ");
for(int element : arr){
System.out.println(element);
}

int rev[] = new int[size];
int j =0;
for(int i = arr.length-1; i>=0; i--){
rev[j] = arr[i];
j++;
}

System.out.println("Reverse Arrays are ");

for(int reverse : rev){
System.out.println(reverse);
}

}
}
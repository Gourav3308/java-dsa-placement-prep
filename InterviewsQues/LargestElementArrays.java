import java.util.*;
class LargestElementArrays{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter size of Arrays");
int size = sc.nextInt();

int [] arr = new int[size];
System.out.println("Enter Arrays elements");
for(int i=0;i<arr.length;i++){
arr[i] = sc.nextInt();
}

for(int i : arr){
System.out.print(i+" ");
}

int max = arr[0];
for(int i =0;i<arr.length;i++){

if(arr[i]>=max){
max= arr[i];
}
else{
break;
}
}

System.out.println("Largest Elemenet is : "+ max);
}
}
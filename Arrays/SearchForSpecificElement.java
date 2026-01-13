import java.util.*;
class SearchForSpecificElement{
public static void main(String [] args){

Scanner sc = new Scanner(System.in);

System.out.println("Enter size of array");
int size = sc.nextInt();

System.out.println("Enter  array  element");
int arr[] = new int[size];

for(int i =0 ; i< arr.length; i++){
arr [i] = sc.nextInt();
}

for(int element : arr){
System.out.println(element);
}

System.out.println("Enter specific element to search");
int search = sc.nextInt();

boolean found = false;
for(int i =0;i< arr.length;i++){
if(arr[i]==search){
System.out.println("Element found at index "+ i);
found = true;
break;
}

}

if(!found){
System.out.println("No such element found");
}

}
}
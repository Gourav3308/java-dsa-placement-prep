class ReverseArrayWithoutNewArray{

public static void reverse(int arr2[]){

int first=0, last = arr2.length-1;
while(first<last){
int temp = arr2[first];
arr2[first] = arr2[last];
arr2[last] = temp;

first++;
last--;

}
}

public static void main(String [] args){

int arr[] = {89,78,63,100,56,43};
for(int i : arr){
System.out.print(i+ " ");
}
System.out.println();

reverse(arr);
for(int i : arr){
System.out.print(i+ " ");
}

}
}

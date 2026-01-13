class FirstOccurrence{

public static int firstOccurrence(int arr[], int key, int i){

if(i==arr.length)
return -1;

if(arr[i]==key){
return i;
}

return firstOccurrence(arr,key,i+1);

}

public static void main(String[] args){
int arr[]={1,5,7,9,3,8,5};
System.out.println(firstOccurrence(arr,10,0));
}
}
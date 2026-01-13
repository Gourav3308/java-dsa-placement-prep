class FindAllOccurrence{

public static void findAllOccurrence(int arr[], int key, int idx){

if(idx==arr.length){
return;
}

if(arr[idx]==key){
System.out.print(idx+" ");
findAllOccurrence(arr, key,idx+1);
}
else{
findAllOccurrence(arr, key,idx+1);
}

}

public static void main(String[] args){
int arr[]={5,2,6,8,2,0,2};

findAllOccurrence(arr,2,0);
}
}
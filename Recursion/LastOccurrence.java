class LastOccurrence{

public static int lastOccurrence(int arr[], int key, int i){

if(i==arr.length){
return -1;
}

int index=lastOccurrence(arr, key, i+1);


if (index != -1) {   
       return index;
}


if(arr[i]==key){
return i;
}



return -1;
}

public static void main(String[] args){
int arr[]={5,5,5,0,3,5};
System.out.println(lastOccurrence(arr,5,0));
}
}
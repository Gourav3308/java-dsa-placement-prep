class ArraysInsertion{

/*   static void insertAtStart(int arr2[], int num){
int size=0;

for(int i : arr2){
if(i!=0){
size++;
}
else{
break;
}
}

for(int i =size; i>0;i--){
arr2[i] = arr2[i-1];
}
arr2[0] = num;
size++;
}         */

/*  static void insertAtEnd(int arr4[], int num){
int size =0;
for(int i : arr4){
if(i!=0){
size++;
}
else{
break;
}
}

arr4[size]= num;
size++;

}    */


static void insertAtPosition(int arr5[], int pos2, int num2){
int size =0;
for(int i : arr5){
if(i!=0){
size++;
}
else{
break;
}
}

for(int i = size; i >= pos2-1; i-- ){
arr5[i] = arr5[i-1];
}
arr5[pos2-1] = num2;
size++;

}

public static void main(String[] args){

int arr[] = new int[10];
arr[0] = 96;
arr[1] = 63;
arr[2] = 70;
arr[3] = 47;
arr[4] = 38;

//insertAtStart(arr, 100);
printArray(arr);

//insertAtEnd(arr, 200);
//printArray(arr);

insertAtPosition(arr, 3, 300);
printArray(arr);
}


static void printArray(int arr3[]){

int size =0;
for(int i : arr3){
if(i!=0){
size++;
}
else{
break;
}
}

for(int i =0; i<size;i++){
System.out.print(arr3[i] + " ");
}
System.out.println(); 
}
}
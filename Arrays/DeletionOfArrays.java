class DeletionOfArrays{

/*  static void deleteFromStart(int arr3[]){
int size=0;
for(int i : arr3){
if(i!=0){
size++;
}
else{
break;
}
}

for(int i = 0;i<size-1;i++){
arr3[i] = arr3[i+1];
}
arr3[size-1] = 0;
size--;
}    */

/*  static void deleteFromEnd(int arr4[]){
int size=0;
for(int i : arr4){
if(i!=0){
size++;
}
else{
break;
}
}

arr4[size-1]=0;
size--;

}    */

static void deleteFromPos(int arr5[], int pos){
int size=0;
for(int i : arr5){
if(i!=0){
size++;
}
else{
break;
}
}

for(int i = pos-1; i<size-1;i++){
arr5[i] = arr5[i+1];
}

arr5[size-1]=0;
size--;
}
public static void main(String [] args){

int arr[] = new int[10];
arr[0]=63;
arr[1]=79;
arr[2]=40;
arr[3]=58;
arr[4]=93;

printArray(arr);

//deleteFromStart(arr);
//printArray(arr);

//deleteFromEnd(arr);
//printArray(arr);

deleteFromPos(arr, 3);
printArray(arr);
}

static void printArray(int arr2[]){
int size=0;
for(int i : arr2){
if(i!=0){
size++;
}
else{
break;
}
}
for(int i =0;i<size;i++){
System.out.print(arr2[i]+ " ");
}
System.out.println();
}
}
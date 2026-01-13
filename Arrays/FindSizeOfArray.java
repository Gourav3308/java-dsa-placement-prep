class FindSizeOfArray{
public static void main(String[] args){

int arr[]= new int[10];

arr[0] = 15;
arr[1] = 78;
arr[2] = 96;
arr[3] = 40;
arr[4] = 65;

int size=0;

try{
for(int i : arr){

if(i!=0){
size++;
}
else{
break;
}
}
}
catch(Exception e){
e.printStackTrace();
}

System.out.println("Size of array is " + size);

for(int i=0;i<size;i++){
System.out.print(arr[i]+ " ");
}

}
}
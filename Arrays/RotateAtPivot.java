class RotateAtPivot{
public static void rotate(int arr2[], int pivot, int target){

// finding the index of the pivot
int index=0;
for(int i=0;i<arr2.length;i++){
if(arr2[i]==pivot){
index=i;
break;
}
}

int rotate[]= new int[arr2.length];
int k =0;
for(int i=index;i<rotate.length;i++){
rotate[k]= arr2[i];
k++;
}


for(int i=0;i<index;i++){
rotate[k]= arr2[i];
k++;
}

for(int ele : rotate){
System.out.print(ele+ " ");
}

int targetindex=0;
for(int i=0;i<rotate.length;i++){
if(rotate[i]==target){
targetindex=i;
}
}
System.out.println("index of target is "+targetindex);
}

public static void main(String[] args){
int arr[] = {4,6,8,13,17,27,29};
rotate(arr,13,27);
}
}
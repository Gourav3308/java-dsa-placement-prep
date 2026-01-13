class printSubArrays{

public static void print(int arr2[]){

int ts=0;

for(int i=0;i<arr2.length;i++){
int start=i;
for(int j=i;j<arr2.length;j++){
int end =j;

for(int k=start;k<=end;k++){
System.out.print(arr2[k]+ " ");

}
ts++;
System.out.println();
}
System.out.println();
}
System.out.println("Total no of printsubarrays "+ ts);
}

public static void main(String[] args){
int arr[]={9,6,10,18,60};
print(arr);
}
}
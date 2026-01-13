class InsertionSorting{
public static void sort(int arr2[]){

for(int i=1;i<arr2.length;i++){
int j=i-1;
int temp= arr2[i];

while(j>=0 && temp<arr2[j]){
arr2[j+1]=arr2[j];
j--;
}

arr2[j+1]=temp;

}

for(int i : arr2){
System.out.print(i+" ");
}
}
public static void main(String[] args){
int arr[]={6,3,8,4,10,7};
sort(arr);
}
}
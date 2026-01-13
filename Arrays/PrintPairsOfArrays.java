class PrintPairsOfArrays{

public static void printPairs(int arr2[]){
int tp=0;
for(int i=0;i<arr2.length;i++){
int curr = arr2[i];
for(int j=i+1;j<arr2.length;j++){
System.out.print("("+curr+ ","+ arr2[j]+ ")"+ ",");
tp++;
}
System.out.println();
}
System.out.println("Total pairs is "+tp);
}
public static void main(String[] args){

int arr[]= {5,6,10,8,3};
printPairs(arr);
}

}
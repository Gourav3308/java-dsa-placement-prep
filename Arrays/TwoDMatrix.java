import java.util.*;
class TwoDMatrix{

public static void search(int arr2[][], int key){
for(int i=0;i<arr2.length;i++){
   for(int j=0;j<arr2[i].length;j++){
     if(arr2[i][j]==key){
        System.out.println("Value is found at index ("+i+","+j+")");
}
}
}
}
public static void main(String[] args){
Scanner sc= new Scanner(System.in);
int matrix[][]=new int[3][3];

for(int i=0;i<3;i++){
   for(int j=0;j<3;j++){
     matrix[i][j]=sc.nextInt();
}
}

for(int i=0;i<3;i++){
    for(int j=0;j<3;j++){
     System.out.print(matrix[i][j]+ " ");
}
System.out.println();
}
search(matrix,6);
}
}
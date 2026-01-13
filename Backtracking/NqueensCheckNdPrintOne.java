class NqueensCheckNdPrintOne{


public static boolean nqueens(char arr[][], int n, int row){

if(row==n){
//print(arr);
return true;
}

for(int j=0;j<arr.length;j++){

    if(isempty(arr,n,row,j)){
        arr[row][j]='Q';
        if(nqueens(arr,n,row+1)){
          return true;
       }
     
      arr[row][j]='.';
}
}
  return false;
}

public static boolean isempty(char arr[][], int n, int row, int col){

//horizontal
for(int j=0;j<arr.length;j++){
    if(arr[row][j]=='Q')
    return false;
 }

// vertical
for(int i=0;i<arr.length;i++){
    if(arr[i][col]=='Q')
     return false;
}

//diagonally right
for(int i=row-1, j=col+1;i>=0 && j<n;i--,j++){
    if(arr[i][j]=='Q')
     return false;
}

//diagonally left
for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
    if(arr[i][j]=='Q')
     return false;
}

return true;
}

public static void print(char arr[][]){
System.out.println("-----------Chess board ------------");
   for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr.length;j++){
        System.out.print(arr[i][j]+" ");
      }
       System.out.println();
   }
}
public static void main(String [] args){
int n=2;
char arr[][]=new char[n][n];

 for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = '.';
            }
        }

if(nqueens(arr,n,0)){
System.out.println("Solution is possible");
print(arr);
}
else{
  System.out.println("Solution is not possible");
}

}
}
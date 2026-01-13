class Nqueens{

static int count=0;

public static void nqueens(char arr[][], int n, int row){

if(row==n){
//print(arr);
count++;
return;
}

for(int j=0;j<arr.length;j++){

    if(isempty(arr,n,row,j)){
        arr[row][j]='Q';
        nqueens(arr,n,row+1);
     
      arr[row][j]='.';
}
}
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
int n=4;
char arr[][]=new char[n][n];

 for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = '.';
            }
        }

nqueens(arr,n,0);
System.out.println("Total ways to placed Queens is "+count);
}
}
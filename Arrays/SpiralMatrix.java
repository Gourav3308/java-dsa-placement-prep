class SpiralMatrix{

public static void spiral(int mat[][]){
int sr=0, sc=0, er=mat.length-1,ec=mat[0].length-1;

while(sr<=er && sc<=ec){

//Top
for(int j=sc;j<=ec;j++){
System.out.print(mat[sr][j]+" ");
}

//Right
for(int i=sr+1;i<=er;i++){
System.out.print(mat[i][ec]+" ");
}

//Bottom
for(int j=ec-1;j>=sc;j--){
if(sr==er){
break;
}
System.out.print(mat[er][j]+" ");
}

//Left
for(int i=er-1;i>sr;i--){
if(sc==ec){
break;
}
System.out.print(mat[i][sc]+" ");
}

sr++;
sc++;
er--;
ec--;

}
}

public static void main(String[] args){
int matrix[][]={ {5,6,8,10},
                 {13,18,7,19},
                 {1,3,17,60},
                 {31,33,37,39}
                };

spiral(matrix);

}
}
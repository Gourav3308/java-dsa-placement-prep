class SearchInTwoDSortedMatrix{

public static boolean search(int arr[][], int key){

int row=0, col=arr.length-1;

while(row<arr.length && col>=0){

if(arr[row][col]==key){
System.out.println("Found at index ("+row+","+col+")");
return true;
}

else if(arr[row][col]>key){
col--;
}
else{
row++;
}
}
System.out.println("Not found");
return false;
}

public static void main(String[] args){

int arr[][]={
          {10,20,30,40},
          {15,25,35,45},
          {27,29,37,48},
          {32,33,39,50}
        };

search(arr,33);
}
}
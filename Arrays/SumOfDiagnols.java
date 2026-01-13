class SumOfDiagnols{
public static int sum(int arr[][]){

int sum=0;
for(int i=0;i<arr.length;i++){
   sum=sum+arr[i][i];

   if(i!=arr.length-1-i)
   sum=sum+arr[i][arr.length-1-i];
}
return sum;

}

public static void main(String[] args){
int arr[][]={
          {6,5,9},
          {1,9,5},
          {7,0,6}     
          };
System.out.println(sum(arr));
}
}
class kadaneAlgo{

public static void findMaxSum(int arr2[]){

int currSum=0, maxSum=Integer.MIN_VALUE;

for(int i=0;i<arr2.length;i++){
currSum=currSum+arr2[i];
if(currSum>maxSum){
maxSum=currSum;
}

}

  if(currSum<0){
  currSum=0;
}
System.out.println("Max subArraysSum is "+maxSum);
}

public static void main(String[] args){

int arr[]={-9, -8, -10, -7, -1, -3};
findMaxSum(arr);
}
}
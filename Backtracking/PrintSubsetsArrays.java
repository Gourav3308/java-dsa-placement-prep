class PrintSubsetsArrays{
public static void printSubsets(int arr[], int idx,String ans){

if(idx==arr.length){
    if(ans.length()==0){
      System.out.println("Null");
   }
   else{
     System.out.println(ans);
   }
return;
} 

printSubsets(arr, idx+1, ans+arr[idx]);   // Element want to be subset
printSubsets(arr,idx+1,ans);                       // Backtracking steps
}

public static void main(String [] args){
int arr[]={1,2,3};
printSubsets(arr,0,"");
}
}
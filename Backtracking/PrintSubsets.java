class PrintSubsets{
public static void printSubsets(String str, int idx,String ans){

if(idx==str.length()){
    if(ans.length()==0){
      System.out.println("Null");
   }
   else{
     System.out.println(ans);
   }
return;
} 

printSubsets(str, idx+1, ans+str.charAt(idx));   // Element want to be subset
printSubsets(str,idx+1,ans);                       // Backtracking steps
}

public static void main(String [] args){
String str="Sonu";
printSubsets(str,0,"");
}
}
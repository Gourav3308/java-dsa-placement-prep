class FirstNdLastOccurrence{

public static int first=-1;
public static int last=-1;

public static void find(String str, int idx,char ch){

if(idx==str.length()){
System.out.println("First occurrence at "+first+ " and last occurrence at "+last);
return;
}

if(str.charAt(idx)==ch){
       if(first==-1){
         first=idx;
    }
       else{
           last=idx;
      }
}

find(str,idx+1,ch);


}


public static void main(String[] args){

String str="sgaagkjadfnauaapo";
find(str,0,'a');

}
}
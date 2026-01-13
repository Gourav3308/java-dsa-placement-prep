import java.util.*;
class DuplicatesParanthesis{

public static boolean duplicates(String str){

Stack<Character> s= new Stack<>();

for(int i=0;i<str.length();i++){
    char ch= str.charAt(i);

   if(ch==')'){
         int count=0;

         while(s.peek()!='('){
            s.pop();
            count++;
          }

         s.pop();

   if(count<1){
         return true;
       }
   } 
    else{
          s.push(ch);
       }

 }
return false;
}

 
public static void main(String[] args){
String str="((a+b)+ (a-b))";
System.out.println(duplicates(str));
}
}
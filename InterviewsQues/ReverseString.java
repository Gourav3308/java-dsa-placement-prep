import java.util.*;
class ReverseString{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter String to check");
String str = sc.nextLine();

String rev="";
for(int i =str.length()-1;i>=0;i--){
rev = rev + str.charAt(i);
}

//System.out.println(rev);
if(rev.equals(str)){
System.out.println("It is a pallindrome");
}
else{
System.out.println("It is not a pallindrome");
}

}
}
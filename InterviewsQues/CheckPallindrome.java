import java.util.*;
class CheckPallindrome{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter to check pallindrome");
int num = sc.nextInt();

int rem = 0; int rev=0; 
int temp = num;
while(temp>0){
rem = temp%10;
rev = rem + rev*10;
temp = temp/10;
}

if(rev==num){
System.out.println("It is a Pallindrome no");

}

else{
System.out.println("It is not a Pallindrome no");
}
}
}
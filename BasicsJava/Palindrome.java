import java.util.*;
class Palindrome{

public static void main(String[] args){

System.out.println("Enter no to check palindrome or not!");

Scanner sc = new Scanner(System.in);

int no= sc.nextInt();

int temp=no;
int rev=0,rem;

while(temp!=0){

rem=temp%10;
rev=rev*10 + rem;
temp =temp/10;
}

if(rev==no){
System.out.println(no+ " is a palindrome ");
}
else
{
System.out.println(no+ " is not a palindrome ");
}
}
}



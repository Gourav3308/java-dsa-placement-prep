import java.util.*;
class FindFactorial{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter the no to find factorial");

long num = sc.nextLong();

if(num==0)
System.out.println("Factorial of " + num+ " is :"+ 1);

if(num<0)
System.out.println("Factorial of negative no is not possible!");

long fact=1;
for(int i=1;i<=num;i++){
fact=fact*i;
}

System.out.println("Factorial of " + num+ " is :"+ fact);
}
}
import java.util.*;
class PrimeNumberCheck{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter no to check prime!");
int num = sc.nextInt();

boolean isPrime = true;
for(int i =2; i<num ;i++){
if(num%i==0){
isPrime = false;
}
}

if(isPrime){
System.out.println("It is a Prime no");
}
else{
System.out.println("It is not a Prime no");
}
}
}
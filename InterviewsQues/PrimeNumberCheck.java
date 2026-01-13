import java.util.*;
class PrimeNumberCheck{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter no to check prime!");
int num = sc.nextInt();

boolean isPrime = true;

if(num==0 || num ==1){
isPrime=false;
}

for(int i =2; i<num ;i++){
if(num%i==0){
isPrime = false;
break;
}
}

if(isPrime==true){
System.out.println("It is a Prime no");
}
else{
System.out.println("It is not a Prime no");
}
}
}
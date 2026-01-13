import java.util.*;
class PrintPrimeNo{
static void isPrime(int rang){

for(int i = 2;i<=rang;i++){

boolean isPrimeno = true;
for(int j =2;j*j<=i;j++){
if(i%j==0){
isPrimeno= false;
break;
}

}
if(isPrimeno==true){
System.out.print(i+ " ");
}
}
}

public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter range to print prime no");
int range = sc.nextInt();


isPrime(range);
}
}
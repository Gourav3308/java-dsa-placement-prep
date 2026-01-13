import java.util.*;
class SimpleFibonacci{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter range to print fibonacci");
int num = sc.nextInt();

int first=0; int second=1; 
for(int i =0;i<num;i++){
System.out.print(first+ " ");
int res= first+ second;
first = second;
second = res;

}

}
}
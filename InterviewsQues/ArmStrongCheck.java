import java.util.*;
class ArmStrongCheck{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Enter no to check Armstrong");
int num = sc.nextInt();

int temp = num; 
int originalno = num;
int sum=0;

int digit=0;
while(num>0){
digit++;
num=num/10;
}


//System.out.println(digit);

while(temp>0){
int last = temp%10;

int power=1;
for(int i =1;i<=digit;i++){
power=power*last;
}
sum= sum+power;
temp=temp/10;
}


if(sum==originalno){
System.out.println("Armstrong no");
}
else{
System.out.println("Not a Armstrong no");
}


}
}
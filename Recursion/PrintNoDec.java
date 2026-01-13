class PrintNoDec{
public static void print(int num){

int i=0;

if(i==num){
return;
}

System.out.print(i+ " ");
i++;
print(num-1);
}

public static void main(String[] args){
print(10);
}
}
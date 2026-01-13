class A{

void divide(int a , int b){
if(b==0){
throw new ArithmeticException("can't divide by zero");
}

System.out.println(a/b);
}
}

class throwKeyword{
public static void main(String[] args){

A a1 = new A();

a1.divide(10,2);
}
}
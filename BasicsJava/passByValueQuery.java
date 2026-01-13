class A{

void addTen(int x){

x=x+10;
System.out.println(x);
}

}

class passByValueQuery{
public static void main(String[] args){

A a1 = new A();
int num=3;
a1.addTen(num);
System.out.println(num);

}
}

abstract class A{

abstract void read();

}

abstract class B{

abstract void read();

}

class C extends A {

public void read(){
System.out.println("Reads book");
}

}

class D extends B {

public void read(){
System.out.println("Write with pen");
}

}

class AbstractInheritance{
public static void main(String[] args){

C c1 = new C();
c1.read();

D d1 = new D();
d1.read();

}
}
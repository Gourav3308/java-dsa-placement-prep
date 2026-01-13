interface A{
public void read();
}

interface B{
public void read();
}

class C implements A,B{
public void read(){
System.out.println("read books from A and B");
}


}

class MultipleInheritance{
public static void main(String[]args){

C c1 = new C();
c1.read();
}
}

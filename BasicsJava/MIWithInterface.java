interface A{

void read();
}

interface B{

//void write();
void read();

}

class C implements A, B{

public void read(){
System.out.println("Read books in C's");
}

public void write(){
System.out.println("Write with pen");
}

}

class MIWithInterface{
public static void main(String[] args){

C c1 = new C();
c1.read();
c1.write();

}
}
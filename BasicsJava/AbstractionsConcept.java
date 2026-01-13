abstract class House{
void foundations(){
System.out.println("Bricks and sands");
}
abstract void design();
}

class Flat extends House{
void design(){
System.out.println("Colorful surface for Flat");
}
}

class Flat2 extends House{
void design(){
System.out.println("Colorful walls for Flat2");
}
}

class AbstractionsConcept{
public static void main(String[]args){
Flat f1 = new Flat();
f1.foundations();
f1.design();

Flat2 f2 = new Flat2();
f2.foundations();
f2.design();
}
}
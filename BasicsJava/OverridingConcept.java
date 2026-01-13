class Animal{

static void eat(){
System.out.println("Animal eat");
}

}

class Elephant extends Animal{
static void eat(){
System.out.println("eat grasses and vegetables");
}
}

class Lion extends Animal{
static void eat(){
System.out.println("eat meat");
}
}

class OverridingConcept{
public static void main(String[]args){

Animal a1 = new Elephant();
a1.eat();

Animal a2 = new Lion();
a2.eat();
}
}
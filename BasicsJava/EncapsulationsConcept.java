class Student{
private String name;


public void setName(String sn){
this.name = sn;
}

public String getName(){
return name;
}

void display()
{
System.out.println(name);
}
}

class EncapsulationsConcept{
public static void main(String[]args){

Student s1= new Student();
//s1.name="Gourav";
//System.out.println(s1.name);

s1.setName("Gourav");
s1.display();
System.out.println(s1.getName());
}
}
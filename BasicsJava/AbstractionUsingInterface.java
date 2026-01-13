interface Vehicle{
public void start();
public void stop();
}

class Car implements Vehicle{
public void start(){
System.out.println("car start with self");
}

public void stop(){
System.out.println("car stop using break");
}
}

class Bike implements Vehicle{
public void start(){
System.out.println("bike start with kick");
}

public void stop(){
System.out.println("bike stop using break");
}
}

class AbstractionUsingInterface{
public static void main(String[]args){

Car c1 = new Car();
c1.start();  c1.stop();

Bike b1 = new Bike();
b1.start();  b1.stop();
}
}
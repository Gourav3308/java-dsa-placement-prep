class SwapTwoNo{
public static void main(String[] args){

int a =10; int b=30;
System.out.println("Before Swapping a = "+a+ ", b = "+b);

// without using third variable
//int temp = a;
//a=b;
//b=temp;

// using third variable

a = a+b;  // a=40
b=a-b;    // b=10
a=a-b;    // a=30

System.out.println("After Swapping a = "+a+ ", b = "+b);
}
}
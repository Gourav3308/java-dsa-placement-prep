class FibonacciSequence{

public static void print(int num, int a , int b){

if(num==0){
return;
}

System.out.print(a+" ");
print(num-1,b,a+b);

}

public static void main(String[] args){
print(5,0,1);
}
}
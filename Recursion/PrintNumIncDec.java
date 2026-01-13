class PrintNumIncDec{

public static void dec(int num){

if(num==0){
System.out.println();
return; 
}

System.out.print(num+" ");
dec(num-1);

}

public static void inc(int num){

if(num==0)
return;

inc(num-1);
System.out.print(num+" ");

}


public static void main(String[] args){

dec(10);
inc(10);
}
}
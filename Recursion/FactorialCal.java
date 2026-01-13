class FactorialCal{

public static int find(int num){

if(num==0)
return 1;

return num* find(num-1);
}

public static void main(String[] args){
System.out.print(find(5));
}
}
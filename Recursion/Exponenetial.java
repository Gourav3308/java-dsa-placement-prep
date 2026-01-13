class Exponenetial{

public static int find(int num, int pow){

if(pow==0){
return 1;
}

return num*find(num,pow-1);
}

public static void main(String[] args){
System.out.println(find(2,4));
}
}
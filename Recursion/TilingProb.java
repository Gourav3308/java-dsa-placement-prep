class TilingProb{

public static int findWays(int n){

if(n==0 || n==1){
return 1;
}

return findWays(n-1)+findWays(n-2);
}

public static void main(String[] args){
System.out.println(findWays(4));
}
}
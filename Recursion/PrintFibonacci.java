class PrintFibonacci{

public static int find(int num){

if(num==0 || num==1)
return num;

return find(num-1)+find(num-2);

}

public static void print(int num){

   for(int i=0;i<num;i++){
      System.out.print(find(i)+" ");
   }
}

public static void main(String[] args){
//System.out.println(find(5));
print(10);
}
}
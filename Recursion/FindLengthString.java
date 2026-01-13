class FindLengthString{
public static int findLengthString(String str,int idx){

if(idx==str.length())
return 0;

return 1+findLengthString(str,idx+1);

}

public static void main(String[] args){
String str="Gourav";
System.out.println(findLengthString(str,0));
}
}
class FindPermutation{

public static void permut(String str, String ans){

if(str.length()==0){
System.out.println(ans);
return;
}

for(int i=0;i<str.length();i++){
char ch=str.charAt(i);
String remove = str.substring(0,i)+str.substring(i+1);
permut(remove,ans+ch);
}

}


public static void main(String[] args){
String str="abc";
permut(str,"");
}
}
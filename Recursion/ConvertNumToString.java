class ConvertNumToString{
public static void convertNumToString(int num){
String words[]={"zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};

if(num==0){
return;
}

int lastdig= num%10;
convertNumToString(num/10);
System.out.print(words[lastdig]+" ");
}

public static void main(String[] args){
int num= 7963;
convertNumToString(num);
} 
}
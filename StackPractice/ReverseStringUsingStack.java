import java.util.*;
class ReverseStringUsingStack{

public static String reverse(String str){

Stack<Character> s = new Stack<>();
int idx=0;

while(idx<str.length()){
s.push(str.charAt(idx));
idx++;
}

StringBuilder st= new StringBuilder();
while(!s.isEmpty()){
char ch=s.pop();
st.append(ch);
}

return st.toString();
}
public static void main(String[] args){
String str= "Gourav";
System.out.println(reverse(str));
}
}
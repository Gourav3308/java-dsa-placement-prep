class RemoveDuplicates{

public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]){

if(idx==str.length()){
System.out.println(newStr);
return;
}

char currchar = str.charAt(idx);

if(map[currchar-'a']==true){
removeDuplicates(str, idx+1,newStr,map);
}

else{
map[currchar-'a']=true;
removeDuplicates(str, idx+1, newStr.append(currchar), map);
}


}

public static void main(String[] args){

String str="sonuusonus";
boolean map[]= new boolean[26];

removeDuplicates(str,0,new StringBuilder(""),map);
}
}
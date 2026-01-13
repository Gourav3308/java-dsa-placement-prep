class ReturnFalseIfDistinctEle{
public static boolean checkEle(int arr2[]){

for(int i=0;i<arr2.length;i++){
int num=arr2[i];
for(int j=i+1;j<arr2.length;j++){
if(arr2[j]==num){
return true;

}

}
}
return false;

}
public static void main(String[] args){
int arr[]={4,9,7,10,3,7,7};
System.out.println(checkEle(arr));
}
}
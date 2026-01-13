class TrapRainWater{
public static int trapWater(int arr[]){
int len = arr.length;

int left[]=new int[len];
left[0]=arr[0];
int Right[]=new int[len];
Right[len-1]=arr[len-1];

for(int i=1;i<len;i++){
left[i]= Math.max(left[i-1], arr[i]);
}

for(int i=len-2;i>=0;i--){
Right[i]=Math.max(Right[i+1],arr[i]);
}

int total=0;

for(int i=0;i<arr.length;i++){
total=total+Math.min(left[i],Right[i])-arr[i];
}
return total;
}


public static void main(String[] args){
int height[]={4, 2, 0, 3, 2, 5};
System.out.println(trapWater(height));
}
}
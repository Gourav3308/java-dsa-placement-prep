class ChocolateDistri{

public static int dist(int arr[], int m){

int maxdiff=0;

for(int i=0;i<arr.length;i++){
 
    for(int j=i+1;j<arr.length;j++){
      int  max=Math.max(arr[i],arr[j]);
       int min=Math.min(arr[i],arr[j]);
       maxdiff=max-min;
     }
  }
return maxdiff;
}

public static void main(String[] args){
int arr[]={3,4,1,9,56,7,9,12};
System.out.println(dist(arr,5));
}
}
import java.util.*;
class AbsoluteDiffMin{

public static void main(String[] args){

int arr1[]={3,2,5,4};
int arr2[]={9,6,2,7};

Arrays.sort(arr1);
Arrays.sort(arr2);

int min=0;

for(int i=0;i<arr1.length;i++){
    min=min+Math.abs(arr1[i]-arr2[i]);
   }

System.out.println("Min Absolute diff is "+min);

 }
}
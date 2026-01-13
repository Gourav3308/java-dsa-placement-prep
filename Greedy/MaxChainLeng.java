import java.util.*;
class MaxChainLeng{

public static void main(String[] args){

int arr[][]={ {5,24},
              {39,60},
              {5,28},
              {27,40},
              {50,90}
            };

Arrays.sort(arr, Comparator.comparingDouble(o->o[1]));

int max=1;
int lastchainleng=arr[0][1];

for(int i=1;i<arr.length;i++){
      if(arr[i][0]>=lastchainleng){
         max++;
         lastchainleng=arr[i][1];
         }
   }

System.out.println("Max chain length is "+max);
}
}
import java.util.*;
class MinNoOfCoins{
public static void main(String[] args){

Integer coins[]={1,2,5,10,20,50,100,500,2000};

Arrays.sort(coins,Comparator.reverseOrder());

ArrayList<Integer> a= new ArrayList<>();

int mincoins=0;
int amount=4060;

for(int i=0;i<coins.length;i++){
     
          if(amount>=coins[i]){

          while(amount>=coins[i]){
          mincoins++;
          a.add(coins[i]);
          amount=amount-coins[i];

          }
         
        }
   }

System.out.println("Min no of coins is "+mincoins);

for(int i : a){
     System.out.print(i+" ");
  }

}
}
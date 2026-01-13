class StockPriceMax{
public static int maxStock(int arr[]){

int buyPrice=Integer.MAX_VALUE;
int maxprofit=0;
for(int i=0;i<arr.length;i++){

if(buyPrice<arr[i]){
int todayprofit=arr[i]-buyPrice;
maxProfit = Math.max(maxProfit, todayProfit);
}
else{
buyPrice=arr[i];
}
}
return maxprofit;
}

public static void main(String[] args){
int prices[]={6,2,8,3,9,5};
System.out.println(maxStock(prices));
}
}
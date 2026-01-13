import java.util.*;
class HistogramMaxArea{

public static void histogram(int arr[]){


int n= arr.length;
int rsa[]=new int[n];
int lsa[]=new int[n];

Stack<Integer> s = new Stack<>();

//next smaller right

for(int i=n-1;i>=0;i--){
        while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
          s.pop();
        }

 if(s.isEmpty()){
     rsa[i]=n;
   }

 else{
     rsa[i]=s.peek();
    }

s.push(i);
   }  

//next smaller left

s = new Stack<>();

for(int i=0;i<n;i++){
        while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
          s.pop();
        }

 if(s.isEmpty()){
     lsa[i]=-1;
   }

 else{
     lsa[i]=s.peek();
    }

s.push(i);
   } 

// cal area;

int max=0;
for(int i=0;i<n;i++){
     int height=arr[i];
     int weight=rsa[i]-lsa[i]-1;
     int curr= height*weight;
     max=Math.max(max,curr);
   }

System.out.println("Max area is "+ max);
}

public static void main(String[] args){
int arr[]={3,4,7,8,5,6};
histogram(arr);
}
}
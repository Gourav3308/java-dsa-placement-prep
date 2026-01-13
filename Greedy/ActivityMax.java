import java.util.*;
class ActivityMax{
public static void main(String[] args){

int str[] = {1, 3, 0, 5, 8, 5};
int end[] = {2, 4, 6, 7, 9, 9};

ArrayList<Integer> a = new ArrayList<>();

int max=0;
max=1;
a.add(0);
int lastidx=end[0];

for(int i=1;i<end.length;i++){
     if(str[i]>=lastidx){
       max++;
       a.add(i);
       lastidx=end[i];
     }
}

System.out.println("Max activity is "+max);

for(int i=0;i<a.size();i++){
     System.out.print("A"+a.get(i)+" ");
   }

}
}
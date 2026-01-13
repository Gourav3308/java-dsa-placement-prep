class TowerOfHanoi{

public static void towerOfHanoi(int n, String src, String helper, String dest){

if(n==1){
  System.out.println("Move disc " + n + " from " + src + " to " + dest);
return;
}

towerOfHanoi(n-1, src, dest, helper);
  System.out.println("Move disc " + n + " from " + src + " to " + dest);
towerOfHanoi(n-1,helper,src,dest);
}


public static void main(String[] args){

int noOfDisc=4;
towerOfHanoi(noOfDisc,"src", "helper", "dest");

}
}
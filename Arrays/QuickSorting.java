class QuickSorting{

public static void quickSort(int arr[], int si, int ei){

if(si>=ei){
return;
}

if(si<ei){
int pvtidx = partition(arr, si, ei);
quickSort(arr, si, pvtidx-1);
quickSort(arr, pvtidx+1,ei);
}

}

public static int partition(int arr[], int si, int ei){
int pivot= arr[ei];
int idx= si-1;

for(int i=si;i<ei;i++){
    if(arr[i]<=pivot){
        idx++;
        int temp= arr[i];
        arr[i]= arr[idx];
        arr[idx]=temp;
    }
}
idx++;
int temp = arr[idx];
arr[idx] = arr[ei];
arr[ei] = temp;


return idx;
}

public static void main(String[] args){
int arr[]={6,1,3,4,8,9,5};
quickSort(arr,0,arr.length-1);

for(int i : arr){
System.out.print(i+" ");
}

}
}
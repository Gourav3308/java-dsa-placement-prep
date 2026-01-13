class SortedArrayToBalanceBST{

static class Node{
int data;
Node left;
Node right;

Node(int data){
this.data=data;
}
}

public static Node create(int arr[], int si, int ei){

if(si>ei){
return null;
}

int mid = (si+ei)/2;
Node root = new Node(arr[mid]);
root.left=create(arr, si, mid-1);
root.right=create(arr, mid+1,ei);
return root;

}

public static void preorder(Node root){

if(root==null){
return;
}

System.out.print(root.data+" ");
preorder(root.left);
preorder(root.right);

}
public static void main(String[] args){
int arr[]={3,5,7,9,10,16,18};

Node root=create(arr,0,arr.length-1);
preorder(root);

}
}
class BSTRange{

static class Node{

int data;
Node left;
Node right;

Node(int data){
this.data=data;
}

}

public static Node insertion(Node root, int val){

if(root==null){
return new Node(val);
}

if(root.data<val){
root.right=insertion(root.right,val);
}

else{
root.left=insertion(root.left, val);
}

return root;
}

public static void range(Node root, int k1, int k2){

if(root==null){
return;
}

if(root.data>=k1 && root.data<=k2){
  range(root.left,k1,k2);
  System.out.print(root.data);
  range(root.right,k1,k2);
}

else if(root.data>k2){
range(root.left,k1,k2);
}
else if(root.data<k1){
range(root.right,k1,k2);
}

}

public static void main(String[] args){

int values[]={6,8,4,9,3,5,1,2};

Node root=null;

for(int i=0;i<values.length;i++){
root = insertion(root,values[i]);
}

range(root,4,8);
}
}
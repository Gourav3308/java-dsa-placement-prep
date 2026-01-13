class BSTSearch{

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

public static void inorder(Node root){

if(root==null){
return;
}

inorder(root.left);
System.out.print(root.data+" ");
inorder(root.right);
}

public static boolean search(Node root, int key){

if(root==null){
return false;
}

if(root.data==key){
return true;
}

if(root.data>key){
return search(root.left,key);
}
else{
return search(root.right,key);
}

}

public static void main(String[] args){

int values[]={6,8,4,9,3,5,1,2};

Node root=null;

for(int i=0;i<values.length;i++){
root = insertion(root,values[i]);
}

inorder(root);

if(search(root,10)){
System.out.println("Key Found");
}
else{
System.out.println("Key not Found");
}

}
}
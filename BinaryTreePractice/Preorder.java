class Preorder{

static class Node{

int data;
Node left;
Node right;

Node(int data){
this.data=data;
this.left=null;
this.right=null;
}
}

static class BinaryTree{

static int idx=-1;

public static Node buildTree(int tree[]){

idx++;

if(idx>=tree.length){
return null;
}

if(tree[idx]==-1){
return null;
}

Node newNode = new Node(tree[idx]);
newNode.left=buildTree(tree);
newNode.right=buildTree(tree);

return newNode;
}

public static void preOrder(Node root){

if(root==null){
return;
}

System.out.print(root.data+" ");
preOrder(root.left);
preOrder(root.right);
}

}

public static void main(String[] args){

int preorder[]={1,3,-1,4,6,-1,-1,7,3,-1,-1};

BinaryTree bt= new BinaryTree();

Node root=bt.buildTree(preorder);
System.out.println(root.data);
bt.preOrder(root);
}
}
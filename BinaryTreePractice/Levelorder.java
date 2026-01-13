import java.util.*;
class Levelorder{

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

public static void levelOrder(Node root){

Queue<Node> q = new LinkedList<>();

if(root==null){
return;
}

q.add(root);
q.add(null);

while(!q.isEmpty()){

Node currNode= q.remove();

    if(currNode==null){
       System.out.println();

       if(q.isEmpty()){
       break;
       }
       else{
       q.add(null);
       }
     
     }
     else{
          System.out.print(currNode.data+" ");
          
          if(currNode.left!=null){
            q.add(currNode.left);
           }
          if(currNode.right!=null){
            q.add(currNode.right);
           }
       }
 }


}

}
public static void main(String[] args){

int preorder[]={1, 2, 4, -1, -1, 5, -1, -1, 3, 6, -1, -1, 7, -1, -1};


BinaryTree bt= new BinaryTree();

Node root=bt.buildTree(preorder);
bt.levelOrder(root);

}
}
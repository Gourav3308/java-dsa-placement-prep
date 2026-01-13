import java.util.*;
class DiameterOfTree{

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

public static int height(Node root){

if(root==null){
return 0;
}

int left = height(root.left);
int right= height(root.right);

return Math.max(left, right)+1;
}

public static int diameter(Node root){

if(root==null){
return 0;
}

int ldiam=diameter(root.left);
int lh=height(root.left);
int rdiam=diameter(root.right);
int rh=height(root.right);
int self=lh+rh+1;

return Math.max(self, Math.max(ldiam, rdiam));

}

public static void main(String[] args){

        Node root = new Node(1);
        root.left = new Node(2);      
        root.right = new Node(3);     

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

System.out.println(height(root));
System.out.println(diameter(root));
}
}
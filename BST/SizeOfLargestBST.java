class SizeOfLargestBST{

static class Node{
int data;
Node left;
Node right;

Node(int data){
this.data=data;
}

}

static class info{
boolean isBST;
int size;
int min;
int max;

info(boolean isBST, int size, int min, int max){
this.isBST=isBST;
this.size=size;
this.min=min;
this.max=max;
}

}

public static int bstmax=0;

public static info bstSize(Node root){

if(root==null){
 return new info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
}
s
info left=bstSize(root.left);
info right=bstSize(root.right);
int size=left.size+right.size+1;

int min = Math.min(root.data, left.min);
int max = Math.max(root.data, right.max);


  if (left.isBST && right.isBST &&
            root.data > left.max && root.data < right.min) {

            bstmax = Math.max(bstmax, size);
            return new info(true, size, min, max);
        }

        return new info(false, size, min, max);

}

public static void main(String[] args){

Node root= new Node(50);
root.left= new Node(30);
root.right= new Node(60);

root.left.left= new Node(5);
root.left.right=new Node(20);

root.right.left= new Node(45);
root.right.right= new Node(70);

root.right.right.right= new Node(80);


        bstSize(root);
        System.out.println("Size of Largest BST = " + bstmax);
}
}
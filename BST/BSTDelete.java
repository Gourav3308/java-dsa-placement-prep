class BSTDelete{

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


public static Node delete(Node root, int val){

if(root==null){
return null;
}

if(root.data>val){
root.left= delete(root.left, val);
return root;
}

if(root.data<val){
root.right= delete(root.right, val);
return root;
}

if(root.data==val){
  
    if(root.right==null && root.left==null){
     return null;
     }

        if (root.left == null) 
         return root.right;

            if (root.right == null) 
            return root.left;


    if(root.right!=null && root.left!=null){
    
       Node succ=sucessor(root.right);
       root.data=succ.data;
       root.right = delete(root.right, succ.data);
       return root;

     }
  }

return root;

}

public static Node sucessor(Node root){

while(root.left!=null){
root=root.left;
}

return root;
}

public static void main(String[] args){

int values[]={6,8,4,9,3,5,1,2};

Node root=null;

for(int i=0;i<values.length;i++){
root = insertion(root,values[i]);
}

inorder(root);
System.out.println();
root=delete(root,5);
inorder(root);
}
}
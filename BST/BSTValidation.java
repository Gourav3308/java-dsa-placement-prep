import java.util.*;
class BSTValidation{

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

public static boolean valid(Node root, Node min, Node max){

if(root==null){
return true;
}

if(min!=null && root.data<=min.data){
return false;
}

if(max!=null && root.data>=max.data){
return false;
}

return valid(root.left, min, root) && valid(root.right, root, max);
} 

public static void main(String[] args){

int values[]={6,8,4,9,3,5,1,2};

Node root=null;

for(int i=0;i<values.length;i++){
root = insertion(root,values[i]);
}

System.out.println(valid(root, null, null));
}
}
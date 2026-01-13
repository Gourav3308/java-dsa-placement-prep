import java.util.*;
class BSTRoot2Leaf{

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

public static void printRoot2leaf(Node root, ArrayList<Integer> path){

if(root==null){
return;
}

path.add(root.data);

if(root.left==null && root.right==null){
print(path);
}

printRoot2leaf(root.left,path);
printRoot2leaf(root.right,path);
path.remove(path.size()-1);

}

public static void print(ArrayList<Integer> path){

for(int i=0;i<path.size();i++){
System.out.print(path.get(i)+"->");
}
System.out.println("Null");
}

public static void main(String[] args){

int values[]={6,8,4,9,3,5,1,2};

Node root=null;

for(int i=0;i<values.length;i++){
root = insertion(root,values[i]);
}

printRoot2leaf(root, new ArrayList<Integer>());
}
}
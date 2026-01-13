class MinDist2Nodes {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node lca(Node root, Node p, Node q) {

        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        Node leftlca = lca(root.left, p, q);
        Node rightlca = lca(root.right, p, q);

        if (leftlca != null && rightlca != null) {
            return root;
        }

        if (leftlca != null) {
            return leftlca;
        }

        return rightlca;
    }

public static int dist(Node root, Node n){

if(root==null){
return -1;
}

if(root==n){
return 0;
}

int leftdist=dist(root.left,n);
int rightdist=dist(root.right,n);

if(leftdist==-1 && rightdist==-1){
return -1;
}
else if(rightdist!=-1){
 return rightdist+1;
}
else{
  return leftdist+1;
}

}

public static int mindis(Node root, Node p, Node q){

Node lca2 = lca(root,p,q);
int dist1=dist(lca2,p);
int dist2=dist(lca2,q);

return dist1+dist2;
}

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        Node p = root.left.left;        
        Node q = root..right.left; // 7

    System.out.println(mindis(root,p,q));   
    }
}

class LowestCommonAncestor {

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

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        Node p = root.right;        // 3
        Node q = root.right.right; // 7

        Node ans = lca(root, p, q);
        System.out.println(ans.data); // Output: 3
    }
}

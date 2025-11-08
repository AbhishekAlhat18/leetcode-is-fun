package binarytrees;

//Pre order Traversal is root->left->right
public class PreOrderTraversal {

    private static class Node {
        private int data;
        private Node left;
        private Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    //TC = O(n)
    //SC = O(n)  (Worst Case) skewed tree   //Space complexity depends on the height of recursion stack or height of tree
    //SC  - O(log(n)) in case of balanced tree
    private static void PreOTraversal(Node root) {

        //Define base case
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        PreOTraversal(root.left);   //Traversal of left subtree exploring each left child until is null
        PreOTraversal(root.right);

    }

    public static void main(String[] args) {
        Node root  = new Node(1);
        root.left  = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.left = new Node(6);

        root.right = new Node(3);
        root.right.left = new Node(7);
        root.right.right = new Node(8);
        root.right.right.left = new Node(9);
        root.right.right.right = new Node(10);

        PreOTraversal(root);
    }
}



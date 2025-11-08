package binarytrees;
//In order traversal is left->root->right.

public class InOrderTraversal {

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
    private static void IOTraversal(Node root) {

            //Base case
            if (root == null) {
                return;
            }

            IOTraversal(root.left);     //Keep visiting left child until child is null
            System.out.print(root.data + " ");
            IOTraversal(root.right);  //Keep visiting left child until child is null
    }


        public static void main(String[] args) {

            //Creating the root.
            Node root = new Node(8);

            //Creating a left child of root
            root.left = new Node(1);

            //Creating a right child of root
            root.right = new Node(5);

            root.left.right = new Node(7);

            root.left.right.right = new Node(10);

            root.right.left = new Node(10);

            root.right.left.left = new Node(6);

            root.right.right = new Node(6);

            //BST tree 2
            //Creating the root.
            Node root2 = new Node(1);

            //Creating a left child of root
            root2.left = new Node(2);

            //Creating a right child of root
            root2.right = new Node(3);

            root2.left.left = new Node(4);

            root2.left.right = new Node(5);

            root2.left.right.left = new Node(6);

            root2.right.left = new Node(7);

            root2.right.right = new Node(8);

            root2.right.right.left = new Node(9);

            root2.right.right.right = new Node(10);

            IOTraversal(root2);


        }

}

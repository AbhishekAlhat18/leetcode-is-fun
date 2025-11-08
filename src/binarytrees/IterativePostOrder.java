package binarytrees;

import java.util.Stack;

public class IterativePostOrder {

    private static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

   private static Stack<Integer> iterativePostorder(Node root){
        Stack<Node> tempStack = new Stack<>();
        Stack<Integer> ans = new Stack<>();

        if (root == null){
            return ans;
        }

        tempStack.push(root);

        while(!tempStack.empty()){
            Node node = tempStack.pop();
            ans.push(node.data);

            if (node.left != null){
                tempStack.push(node.left);
            }

            if (node.right != null){
                tempStack.push(node.right);
            }
        }

    return ans;
   }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.left = new Node(6);
        root.right.left.right = new Node(7);
        root.right.left.right.right = new Node(8);

        Stack<Integer> result = iterativePostorder(root);
        while (!result.empty()){
            System.out.print(result.pop() + " ");
        }

    }

}

package binarytrees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativeInOrder {

    private static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    //Iterative Inorder(Left->root->right) traversal

    private static List<Integer> iterativeInorder(Node root){

        List<Integer> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        Stack<Node> stack = new Stack<>();

        Node current = root;  //very important start from root


        while(current != null || !stack.empty()){

            //Travel to leftmost child(node) using current
            while (current!=null){
                stack.push(current);
                current = current.left;
            }

            //pop leftmost node
            current  = stack.pop();
            ans.add(current.data);

            //Now move to right
            current = current.right;

        }

        return  ans;

    }

    public static void main(String[] args) {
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

        List<Integer> result = iterativeInorder(root2);
        System.out.println(result);

    }
}

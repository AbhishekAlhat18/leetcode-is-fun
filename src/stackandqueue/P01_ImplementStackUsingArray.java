package stackandqueue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class P01_ImplementStackUsingArray {


    private static class MyStack{
        int top = -1;     // top of stack
        private final int[] arr  = new int[100];     //Declare an array


        public void push(int val){

            if(top == arr.length -1 ){
                System.out.println("Stack Overflow");
            }

            top++;

            arr[top] = val;

        }

        public int peek(){
            if(top == -1){
                System.out.println("Stack is empty, no top element");
                return -1;
            }

            return arr[top];
        }

        public int pop(){
            int storeTop = arr[top];

            top--;

            return storeTop;

        }


        public void print(){

            if(top  == -1){
                System.out.println("Stack is empty");
                return;
            }

            for (int i = 0; i <= top; i++){
                System.out.print(arr[i] +" ");
            }
            System.out.println();
        }

    }


    public static void main(String[] args) {

        MyStack stack = new MyStack();

        stack.push(5);
        stack.push(4);
        stack.push(3);
        stack.push(878);
        stack.push(999);

        stack.print();

        System.out.println(stack.pop());

        System.out.println(stack.pop());

        System.out.println(stack.pop());

        System.out.println(stack.pop());

        System.out.println(stack.pop());

        System.out.println(stack.peek());

        Queue<Integer> q = new LinkedList<>();

    }
}

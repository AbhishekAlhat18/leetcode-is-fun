package stackandqueue;

import java.util.LinkedList;
import java.util.Queue;


//Implementation of stack using queue.
//TC: O(n)
//SC: O(n)
public class P03_ImplementStackUsingQueue {

    private static class MyStack {
        Queue<Integer> queue;

        public MyStack() {
            this.queue = new LinkedList<>();
        }

        public void push(int x) {
            queue.add(x);
            for(int i = 0; i < queue.size()-1; i++){    //loop runs (queue.size - 1)- so n times.
                queue.add(queue.remove());
            }

        }

        public int pop() {
            return queue.remove();
        }

        public int top() {
            return queue.peek();
        }

        public boolean empty() {
            return queue.isEmpty();
        }
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(3);
        stack.push(9);
        stack.push(4);  //last in

        System.out.println(stack.pop());    //return 4 last in first out
        System.out.println(stack.pop());    //return 9
        System.out.println(stack.empty());
    }
}

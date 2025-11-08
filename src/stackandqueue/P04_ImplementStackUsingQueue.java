package stackandqueue;

import java.util.Stack;

public class P04_ImplementStackUsingQueue {

    private static class MyQueue{
        Stack<Integer> stack;
        Stack<Integer> queue;

        public MyQueue(){
            stack = new Stack<>();
            queue = new Stack<>();
        }

        private void add(int x){
            while(!queue.empty()){
                
            }

            stack.push(x);

        }
    }
}

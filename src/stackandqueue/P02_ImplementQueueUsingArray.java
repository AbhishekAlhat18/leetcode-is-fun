package stackandqueue;

import java.util.NoSuchElementException;
import java.util.Queue;

public class P02_ImplementQueueUsingArray {

    private static class MyQueue{
        private final int  size = 100;

        private final int[] arr = new int[size];

        int head = -1;
        int tail = -1;

        private void add(int val){

            if(tail == arr.length - 1){
                System.out.println("Cannot insert, Queue is full");
                return;
            }
            if (head == -1 && tail ==-1) {
                head++;
                tail++;
                arr[head] = val;
                return;
            }
            tail++;
            arr[tail] = val;

        }

        private int remove(){
            if (tail == -1 || head > tail ){
                throw  new NoSuchElementException("Cannot remove. Queue is empty");

            }
            int storeHead = arr[head];
            head++;

            if(head > tail){
                head = -1;
                tail = -1;
            }
            return storeHead;

        }

        private int peek(){
            if (tail == -1 || head > tail){
                throw new NoSuchElementException("Cannot peek. Queue is empty");
            }

            return arr[head];
        }

        private void print(){
            if (head == -1 && tail == -1){
                throw new RuntimeException("Cannot print. Queue is empty.");

            }
            int i = head;
            while(i <= tail){
                System.out.print(arr[i] +" ");
                i++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.add(121);
        queue.add(131);
        queue.add(141);
        queue.add(151);

        queue.print();
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        //System.out.println(queue.remove());

        //System.out.println(queue.peek());

        //queue.print();

        queue.add(201);
        queue.add(202);
//
        queue.print();

    }


}

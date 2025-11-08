package linkedlist;

public class P01_CreateLinkedList {

    static class Node{
        int val;
        Node next; //holds reference(memory address) to next elements

        // Constructor allows us to create a node with a link to another node
        public Node(int val, Node next){
            this.val = val;
            this.next = next;
        }

        //end node or LinkedList with single element
        public Node(int val){
            this.val = val;
            this.next = null;
        }
    }

    private static class MyLinkedList{
        Node head;

        public MyLinkedList(){
            this.head = null;
        }

        public void add(int val){
            if (this.head == null){
                this.head = new Node(val);   //Initialize head
            }else {
                Node current = head;
                while(current.next != null){
                    current = current.next;

                }
                current.next = new Node(val);
            }

        }

        public void printLinkedList(){
            Node temp = head;

            if (temp == null){
                head = null;
                System.out.println(head);

            }

            while(temp != null){
                System.out.print(temp.val+ " ->" );
                temp = temp.next;
            }
            System.out.print("null");
        }



    }
    public static void main(String[] args) {
        int [] arr = {10,20,30};


        //Creating a node
//        Node node1 = new Node(arr[0],new Node(arr[1]));
//        System.out.println(node1.val); //This should print 10
//        System.out.println(node1.next.val);   //This should print 20
//        System.out.println(node1.next.next);  //This should print null

        //Creating MyLinkedList
        P01_CreateLinkedList.MyLinkedList myLinkedList = new MyLinkedList();
        //myLinkedList.printLinkedList();
        myLinkedList.add(5);
        //System.out.println(myLinkedList.head.val);
        myLinkedList.add(10);
        //System.out.println(myLinkedList.head.next.val);
        myLinkedList.add(15);
        //System.out.println(myLinkedList.head.next.next.val);
        myLinkedList.add(20);
        myLinkedList.printLinkedList();
        //System.out.println(myLinkedList.head.next.next.next.val);
        //System.out.println(myLinkedList.head.next.next.next.next.val);



    }
}

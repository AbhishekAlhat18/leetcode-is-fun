package linkedlist;

public class P02_LinkedListOperation {

    class Node{
        int val;
        Node next;

        //new Node
        public Node(int val,Node node){
            this.val = val;
            this.next = node;
        }

        //end node
        public Node(int val){
            this.val = val;
            this.next = null;
        }
    }

    private class MyLinkedList{
        Node head;
        int size = 0;
        public void add(int val){
            if(this.head == null){
                //P02_InsertNode outer  = new P02_InsertNode(); //if this class was static

                this.head = new Node(val);


            }else {
                //P02_InsertNode outer  = new P02_InsertNode(); //if this class was static
                Node current = head;
                while(current.next != null ){
                    current = current.next;
                }
                current.next = new Node(val);

            }
        }

        //Logic to return size is right, but it is calculated every time making time complexity O(n)
        //Instead maintaining a size variable is better approach whenever a new node is created or node is removed
        private int Size(){
            int size = 0;
            Node current = head;
            while(current != null){
                size++;
                current = current.next;
            }
            return size;
        }

        public void print(){
            Node temp = this.head;
            while(temp != null){
                System.out.print(temp.val +"->");
                temp = temp.next;
            }
            System.out.print("null");
            System.out.println();
        }

        public void addFirst(int val){
            Node newNode = new Node(val);
            newNode.next = this.head;  //This can also be passed in 2 args-constructor with next as this.head
            this.head = newNode;
        }

        public void removeFirst(){
            if (head == null){
                System.out.println("List is empty");
                return;
            }

            this.head = this.head.next;

        }

        public void removeLast(){

            if (this.head == null){
                System.out.println("List is empty");
                return;
            }

            if (this.head.next == null){
                this.head = null;
                return;
            }

            Node current  = this.head;
            while(current.next.next != null){  //if only one node exist that is the head current.next will be null and will throw NullPointerException
                current = current.next;  //second Last Node
            }
            current.next = null;
        }

        public void deleteNode(Node node){
            Node current = this.head;
            while(current.val != node.val){
                current = current.next;
            }
            Node temp = current.next;
            current.val = current.next.val;
            current.next = current.next.next;  //point
            temp.next = null;


        }

        public void remove(int val){
            //check if Linked List is empty
            if (this.head == null){
                System.out.println("List is empty");
                return;
            }

            //if the node deleted is to be head node;
            if (this.head.val == val){
             //this.head = this.head.next;
                removeFirst();
                return;
            }

            Node current  = this.head;

            while(current.val != val  && current.next != null){
                current = current.next;

            }

            //To delete tail node
            if (current.next == null && current.val == val){
               // System.out.println("Please make use of function 'removeLast()' for the operation.");
                removeLast();
                return;

            }

            if (current.next == null){   //element does not exist
                System.out.println("Element not found");
                return;
            }

            current.val = current.next.val;    //copying data of front node   11 21 31 61 -> 61 null
            current.next = current.next.next;  //changing reference of current node to node present in front of deleted node

        }


        public boolean isPresent(int val){
            if (this.head == null){
                System.out.println("List is Empty");
                return false;
            }
            Node current = this. head;
            while(current.val != val && current.next != null){
                current = current.next;
            }

            return current.val == val;
        }


    }
    public static void main(String[] args) {

       P02_LinkedListOperation p02InsertNode = new P02_LinkedListOperation();
       MyLinkedList list = p02InsertNode.new MyLinkedList();
//       Node node1 = p02InsertNode.new Node(11);
//       Node node2 = p02InsertNode.new Node(21);
//       Node node3 = p02InsertNode.new Node(31);
//       Node node4 = p02InsertNode.new Node(41);
//       Node node5 = p02InsertNode.new Node(51);



       list.add(21);
       list.add(31);
       list.add(41);
       list.addFirst(11);    //41 11 21 51 -> null  51
       list.add(51);
       list.add(61);
       //list.deleteNode(node1);
       list.addFirst(121);
       list.print();
       list.remove(61);
       list.remove(121);
//        list.remove(51);
//        list.remove(41);
//       list.remove(11);
//       list.remove(21);
//       list.remove(31);
//       list.remove(31);
       list.print();
//       list.removeFirst();
//       list.print();
//       list.remove(61);
//       list.print();
//       System.out.println(list.isPresent(61));
       System.out.println(list.Size());
       //list.removeLast();
       //list.removeLast();
       //list.print();
       //System.out.println(list.Size());


    }


}

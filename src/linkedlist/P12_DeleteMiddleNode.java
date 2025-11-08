package linkedlist;

public class P12_DeleteMiddleNode {

    private static class Node {

        int val;
        Node next;

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }

        public Node(int val) {
            this.val = val;
        }

    }

    private static class myLinkList {
        Node head;

        private void add(Node node) {
            if (this.head == null) {
                this.head = node;
                return;
            }
            Node temp = this.head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = node;
        }

        private void print() {
            if (this.head == null) {
                System.out.println("List is empty");
            }
            Node temp = this.head;
            while (temp != null) {
                System.out.print(temp.val + "->");
                temp = temp.next;
            }
            System.out.print("null");
            System.out.println();

        }

        private void deleteMidNodeOpt() {
            if (this.head == null) {
                System.out.println("List is empty");
            }
            //First we will find mid of LinkList
            Node slow = this.head;
            Node fast = this.head;
            Node prevNode = null;
            while (fast != null && fast.next != null) {
                prevNode = slow;
                slow = slow.next;
                fast = fast.next.next;
            }
            if (prevNode != null && prevNode.next != null && slow != null) {
                prevNode.next = slow.next;
            }
        }

    }
    public static void main(String[] args) {
        myLinkList list = new myLinkList();
        list.add(new Node(5));
        list.add(new Node(1));
        list.add(new Node(2));
        list.add(new Node(3));
//        list.add(new Node(7));
//        list.add(new Node(9));

        list.print();
        list.deleteMidNodeOpt();
        list.print();
    }


}





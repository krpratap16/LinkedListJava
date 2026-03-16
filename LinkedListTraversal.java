class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListTraversal {

    public static void traverse(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(12);
        head.next = new Node(5);
        head.next.next = new Node(6);
        head.next.next.next = new Node(8);

        traverse(head);
    }
}
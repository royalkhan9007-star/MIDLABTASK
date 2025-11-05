package Midlabtask4;

class Node {
    int data;
    Node prev, next;

    Node(int d) {
        data = d;
        prev = next = null;
    }
}

public class DList {

    public static void main(String[] args) {


        Node head = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);

        head.next = n2;
        n2.prev = head;
        n2.next = n3;
        n3.prev = n2;
        n3.next = n4;
        n4.prev = n3;

        // Insert at beginning (5)
        Node newHead = new Node(5);
        newHead.next = head;
        head.prev = newHead;
        head = newHead;

        // Insert after 20 (25)
        Node temp = head;
        while (temp.data != 20) {
            temp = temp.next;
        }

        Node newNode = new Node(25);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;

        // Del last node
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.prev.next = null;

        // Dis final list
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
    }
}


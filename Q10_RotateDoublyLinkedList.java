
import java.util.Scanner;

class Q10_RotateDoublyLinkedList {

    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head = null;

    static void insert(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    static void rotate(int k) {
        if (head == null || k == 0) {
            return;
        }

        Node current = head;

        // Find the K-th node
        for (int i = 1; i < k; i++) {
            current = current.next;
        }

        // Current is the K-th node
        Node newHead = current.next;

        if (newHead == null) {
            return;
        }

        Node tail = newHead;

        // Find the last node
        while (tail.next != null) {
            tail = tail.next;
        }

        // Connect old tail to old head
        tail.next = head;
        head.prev = tail;

        // Break the list at K
        current.next = null;
        newHead.prev = null;

        // Update head
        head = newHead;
    }

    static void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void displayBackward() {
        if (head == null) return;

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            insert(sc.nextInt());
        }

        int k = sc.nextInt();

        rotate(k);

        displayForward();
        displayBackward();

        sc.close();
    }
}


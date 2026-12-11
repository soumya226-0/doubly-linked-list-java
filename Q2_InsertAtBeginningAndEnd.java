
import java.util.Scanner;

public class Q2_InsertAtBeginningAndEnd {

    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    static class DoublyLinkedList {

        Node head, tail;

        void addLast(int value) {

            Node newNode = new Node(value);

            if (head == null) {
                head = tail = newNode;
            }
            else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        void addFirst(int value) {

            Node newNode = new Node(value);

            if (head == null) {
                head = tail = newNode;
            }
            else {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            }
        }

        void printBothDirections() {

            Node current = head;

            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }

            System.out.println();

            current = tail;

            while (current != null) {
                System.out.print(current.data + " ");
                current = current.prev;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            list.addLast(value);
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        list.addFirst(x);

        list.addLast(y);

        list.printBothDirections();

        sc.close();
    }
}

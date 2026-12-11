
import java.util.Scanner;

public class Q3_InsertAfterGivenPosition {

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

        void insertAfter(int x, int position) {

            Node current = head;

            for (int i = 0; i < position; i++) {
                current = current.next;
            }

            Node newNode = new Node(x);

            Node nextNode = current.next;

            newNode.prev = current;
            newNode.next = nextNode;

            current.next = newNode;

            if (nextNode != null) {
                nextNode.prev = newNode;
            }
            else {
                tail = newNode;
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
        int p = sc.nextInt();

        list.insertAfter(x, p);

        list.printBothDirections();

        sc.close();
    }
}


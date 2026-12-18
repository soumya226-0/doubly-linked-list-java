
import java.util.Scanner;

class Q9_FindPairsWithGivenSum {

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

    static void findPairs(int target) {
        if (head == null) {
            System.out.println("-1");
            return;
        }

        Node left = head;
        Node right = head;

        while (right.next != null) {
            right = right.next;
        }

        boolean found = false;

        while (left != right && left.prev != right) {

            int sum = left.data + right.data;

            if (sum == target) {
                System.out.println(left.data + " " + right.data);
                found = true;

                left = left.next;
                right = right.prev;
            }
            else if (sum < target) {
                left = left.next;
            }
            else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            insert(sc.nextInt());
        }

        int target = sc.nextInt();

        findPairs(target);

        sc.close();
    }
}

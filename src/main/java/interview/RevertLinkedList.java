package interview;

import org.jetbrains.annotations.Nullable;

public class RevertLinkedList {

    public static void main(String[] args) {
        Node head = new Node(0);
        Node next = new Node(1);
        head.setNext(next);
        for (int i = 2; i < 10; i++) {
            Node temp = new Node(i);
            next.setNext(temp);
            next = temp;
        }
        print(head);
        print(revert(head));
    }


    static Node revert(Node head) {
        // TODO: implement it
        throw new IllegalArgumentException("not implemented");
    }

    static void print(Node head) {
        System.out.println("Printing node list: ");
        while (head != null) {
            System.out.println(head.value());
            head = head.next();
        }
    }

    static class Node {
        private final int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public int value() {
            return value;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        @Nullable
        public Node next() {
            return next;
        }
    }

}

/**
 * Решение
 *
     Node newNext = null;
     var current = head;
     Node next;

     while (current != null) {
         next = current.next();
         current.setNext(newNext);
         newNext = current;
         current = next;
     }
     return newNext;
 */

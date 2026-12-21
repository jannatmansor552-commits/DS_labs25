package assignment_1;

public class Assignment {

        // Question 1: Clone an Array

        public static int[] cloneArray(int[] arr) {

            int[] newArray = new int[arr.length];

            for (int i = 0; i < arr.length; i++) {
                newArray[i] = arr[i];
            }

            return newArray;
        }
    // Question 3: Remove a Specific Element from an Array

    public static int[] removeElement(int[] arr, int value) {

        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return arr;
        }

        int[] newArray = new int[arr.length - 1];

        for (int i = 0; i < index; i++) {
            newArray[i] = arr[i];
        }

        for (int i = index; i < newArray.length; i++) {
            newArray[i] = arr[i + 1];
        }

        return newArray;
    }
    // Question 5: Concatenate Two Linked Lists

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node concatenate(Node head1, Node head2) {

        if (head1 == null) {
            return head2;
        }

        Node current = head1;

        while (current.next != null) {
            current = current.next;
        }

        current.next = head2;

        return head1;
    }
    // Question 7: Search for an Element in Singly Linked List

    public static int searchSinglyList(Node head, int value) {

        Node current = head;
        int position = 1;

        while (current != null) {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }
    // Question 9: Remove a Specific Position from Singly Linked List

    public static Node removePosition(Node head, int position) {

        if (head == null || position < 1) {
            return head;
        }

        if (position == 1) {
            return head.next;
        }

        Node current = head;

        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null || current.next == null) {
            return head;
        }

        current.next = current.next.next;

        return head;
    }
    // Question 11: Traverse Doubly Linked List in Reverse

    static class DoublyNode {
        int data;
        DoublyNode next;
        DoublyNode prev;

        DoublyNode(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static void traverseReverse(DoublyNode head) {

        if (head == null) {
            return;
        }

        DoublyNode current = head;

        while (current.next != null) {
            current = current.next;
        }

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
    }
    // Question 13: Insert a Node in Circular Linked List

    static class CircularNode {
        int data;
        CircularNode next;

        CircularNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static CircularNode insertCircular(CircularNode head, int value) {

        CircularNode newNode = new CircularNode(value);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        CircularNode current = head;

        while (current.next != head) {
            current = current.next;
        }

        current.next = newNode;
        newNode.next = head;

        return head;
    }
    // Question 15: Search in Circular Linked List

    public static boolean searchCircular(CircularNode head, int value) {

        if (head == null) {
            return false;
        }

        CircularNode current = head;

        do {
            if (current.data == value) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }








}

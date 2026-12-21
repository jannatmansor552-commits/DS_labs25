package assignment_1;

public class Main {
    public static void main(String[] args) {

        // Question 1
        int[] arr = {10, 20, 30, 40, 50};

        int[] copy = Assignment.cloneArray(arr);

        System.out.println("Original Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nCloned Array:");

        for (int i = 0; i < copy.length; i++) {
            System.out.print(copy[i] + " ");
         }

        // Question 3

        int[] numbers = {10, 20, 30, 40, 50};

        int[] result = Assignment.removeElement(numbers, 30);

        System.out.println("\nArray after removing 30:");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        // Question 5

        Assignment.Node head1 = new Assignment.Node(10);
        head1.next = new Assignment.Node(20);
        head1.next.next = new Assignment.Node(30);

        Assignment.Node head2 = new Assignment.Node(40);
        head2.next = new Assignment.Node(50);
        head2.next.next = new Assignment.Node(60);

        Assignment.Node listresult = Assignment.concatenate(head1, head2);

        System.out.println("\nConcatenated Linked List:");

        while (listresult != null) {
            System.out.print(listresult.data + " ");
            listresult = listresult.next;
        }
        // Question 7

        Assignment.Node head = new Assignment.Node(10);

        head.next = new Assignment.Node(20);
        head.next.next = new Assignment.Node(30);
        head.next.next.next = new Assignment.Node(40);
        head.next.next.next.next = new Assignment.Node(50);

        int position = Assignment.searchSinglyList(head, 30);

        if (position != -1) {
            System.out.println("\nElement found at position: " + position);
        } else {
            System.out.println("\nElement not found");
        }
        // Question 9

        Assignment.Node head9 = new Assignment.Node(10);

        head9.next = new Assignment.Node(20);
        head9.next.next = new Assignment.Node(30);
        head9.next.next.next = new Assignment.Node(40);
        head9.next.next.next.next = new Assignment.Node(50);

        head9 = Assignment.removePosition(head9, 3);

        System.out.println("\nAfter removing position 3:");

        while (head9 != null) {
            System.out.print(head9.data + " ");
            head9 = head9.next;
        }
        // Question 11

        Assignment.DoublyNode d1 = new Assignment.DoublyNode(10);
        Assignment.DoublyNode d2 = new Assignment.DoublyNode(20);
        Assignment.DoublyNode d3 = new Assignment.DoublyNode(30);
        Assignment.DoublyNode d4 = new Assignment.DoublyNode(40);
        Assignment.DoublyNode d5 = new Assignment.DoublyNode(50);

        d1.next = d2;
        d2.prev = d1;

        d2.next = d3;
        d3.prev = d2;

        d3.next = d4;
        d4.prev = d3;

        d4.next = d5;
        d5.prev = d4;

        System.out.println("\nDoubly Linked List in Reverse:");

        Assignment.traverseReverse(d1);


        // Question 13

        Assignment.CircularNode c1 = new Assignment.CircularNode(10);
        Assignment.CircularNode c2 = new Assignment.CircularNode(20);
        Assignment.CircularNode c3 = new Assignment.CircularNode(30);

        c1.next = c2;
        c2.next = c3;
        c3.next = c1;

        Assignment.CircularNode circularHead =
                Assignment.insertCircular(c1, 40);

        System.out.println("\nCircular Linked List after insertion:");

        Assignment.CircularNode temp = circularHead;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != circularHead);
        // Question 15

        boolean found = Assignment.searchCircular(circularHead, 30);

        if (found) {
            System.out.println("\nElement found in Circular Linked List");
        } else {
            System.out.println("\nElement not found");
        }














    }






}

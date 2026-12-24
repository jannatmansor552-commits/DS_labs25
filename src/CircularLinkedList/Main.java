
package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist = new CircularLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(2);
        clist.addFirst(6);
        clist.addLast(8);
        clist.addLast(3);
        clist.addLast(5); //     2 1 8 3
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst()); //2
        System.out.println(clist.getLast());// 3
        clist.display(); // 2-->1-->8-->3--> go first 2
        clist.rotate();
        clist.display();//1-->8-->3-->2--> go first 1

    }
}
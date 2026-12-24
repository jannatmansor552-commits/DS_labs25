
    package SinglyLinkedList;

    public class Main {
        public static void main(String[] args) {
            SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
            slist.addFirst("a");
            slist.addFirst("b");
            slist.addFirst("c");
            slist.addLast("q");
            slist.addLast("z");  //     b a q
            slist.removeFirst();
            slist.removeLast();

            System.out.println(slist.getFirst()); //b
            System.out.println(slist.getLast());//q

            slist.display();//b-->a-->q--->null

        }
    }


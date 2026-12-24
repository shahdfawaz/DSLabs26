package SingleLinkedList;

public class Main {
    public static void main(String[] args) {
        SingleLinkedList<Number> slist = new SingleLinkedList <Integer>();
        slist.addFirst(10);
        slist.addFirst(20);
        slist.addFirst(30);
        slist.addLast(90);
        slist.addLast(80);
        slist.removeFirst();
        System.out.println(slist.getFirst());
        slist.removeLast();
        System.out.println(slist.getLast());
        slist.display();
    }
}
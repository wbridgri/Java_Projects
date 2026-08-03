import java.util.ArrayList;

public class PriorityQueue<E extends Comparable<E>> {
    private ArrayList<E> list = new ArrayList<>();

    public void enqueue(E item) {

    int index = 0;

    while (index < list.size() && list.get(index).compareTo(item) <= 0) {
        index++;
    }
        list.add(index, item);
    }


    public E dequeue() {
        // TODO: Remove highest priority item
        if(list.isEmpty())
            return null;
        return list.remove(0);
    }

    public int getSize() {
        return list.size();
    }

    public static void main(String[] args) {
        // TODO: Add test code using Book
        
        PriorityQueue<Book> queue = new PriorityQueue<>();

        queue.enqueue(new Book("Book A", 5));
        queue.enqueue(new Book("Book B", 2));
        queue.enqueue(new Book("Book C", 4));

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }
}

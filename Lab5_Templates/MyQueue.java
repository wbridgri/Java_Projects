import java.util.LinkedList;

public class MyQueue<E> {
    private LinkedList<E> list = new LinkedList<>();

    public void enqueue(E item) {
        // TODO: Implement enqueue
        list.addLast(item);
    }

    public E dequeue() {
        // TODO: Implement dequeue
        if(isEmpty())
            return null;

        return list.removeFirst();
    }

    public E peek() {
        // TODO: Implement peek
        if(isEmpty())
            return null;

        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int getSize() {
        return list.size();
    }

    public String toString() {
        return list.toString();
    }

    public static void main(String[] args) {
        // TODO: Add test code here
        MyQueue<String> queue = new MyQueue<>();
        //en
        queue.enqueue("A");
        System.out.println(queue);

        queue.enqueue("B");
        System.out.println(queue);

        queue.enqueue("C");
        System.out.println(queue);
        //DQ :)
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }
}

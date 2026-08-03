import java.util.ArrayList;

public class MyStack<E> {
    private ArrayList<E> list = new ArrayList<>();

    public void push(E item) {
        // TODO: Implement push
        list.add(item);
    }

    public E pop() {
        // TODO: Implement pop
        if(isEmpty())
            return null;
        E item = list.get(getSize() - 1);
        list.remove(getSize() - 1);
        return item;
    }

    public E peek() {
        // TODO: Implement peek
        if(isEmpty())
            return null;
        return list.get(getSize() - 1);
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
        /**
         * Pushing three strings
         * Printing the stack after each push
         * Popping and printing elements
         */
        MyStack<String> stack = new MyStack<>();

        //Pushing three strings AND printing the stack after each push 
        stack.push("A");
        System.out.println(stack);
        stack.push("B");
        System.out.println(stack);
        stack.push("C");
        System.out.println(stack);
        //Popping AND printing elements
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());


    }
}

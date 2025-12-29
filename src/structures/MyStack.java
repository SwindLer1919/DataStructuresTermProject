package structures;

import java.util.ArrayList;

public class MyStack<T> {
    // We use a dynamic list to store the data
    private ArrayList<T> stackList;

    public MyStack() {
        this.stackList = new ArrayList<>();
    }

    public void push(T item) {
        stackList.add(item);
    }

    public T pop() {
        if (isEmpty()) return null;
        // Remove the last added element (LIFO logic)
        return stackList.remove(stackList.size() - 1);
    }

    public T peek() {
        if (isEmpty()) return null;
        return stackList.get(stackList.size() - 1);
    }

    public boolean isEmpty() {
        return stackList.isEmpty();
    }

    public int size() {
        return stackList.size();
    }
}
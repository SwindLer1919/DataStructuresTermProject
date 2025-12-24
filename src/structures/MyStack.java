package structures;

import java.util.EmptyStackException;

// A custom Stack implementation using a Linked List approach.
// I need this for the "Undo" feature (LIFO - Last In, First Out).

public class MyStack<T> {
    private Node<T> top; // Points to the top element of the stack
    private int size;

    public MyStack() {
        this.top = null;
        this.size = 0;
    }

    // Pushes a new item onto the top of the stack
    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top; // The new node points to the old top
        top = newNode;      // Update top to be the new node
        size++;
    }

    // Removes and returns the item at the top
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T data = top.data;
        top = top.next; // Move top to the next element
        size--;
        return data;
    }

    // Looks at the object at the top without removing it
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    // Checks if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
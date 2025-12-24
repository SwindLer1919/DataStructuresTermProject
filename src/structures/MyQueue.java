package structures;

import java.util.NoSuchElementException;

// A custom Queue implementation.
// This is necessary for standard doctor appointments (FIFO - First In, First Out).

public class MyQueue<T> {
    private Node<T> front; // The item at the front (to be removed next)
    private Node<T> rear;  // The item at the back (where we add new items)
    private int size;

    public MyQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // Adds an item to the end of the queue (Enqueue)
    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);

        if (rear == null) {
            // If queue is empty, both front and rear are the same
            front = newNode;
            rear = newNode;
        } else {
            // Link the new node to the end and update rear
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Removes and returns the item from the front (Dequeue)
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        T data = front.data;
        front = front.next; // Move front to the next node

        if (front == null) {
            // If the queue became empty, rear must also be null
            rear = null;
        }

        size--;
        return data;
    }

    // Peeks at the front item without removing it
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}
package structures;

import java.util.Iterator;
import java.util.NoSuchElementException;

// My custom implementation of a Singly Linked List.
// I used 'Iterable' here so I can easily loop through the list using a for-each loop in Java.
public class MyLinkedList<T> implements Iterable<T> {
    private Node<T> head; // The starting point of the list
    private int size;     // Keeps track of how many elements are in the list

    public MyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Adds a new element to the end of the list
    // I iterate from the head to the last node to link the new node.
    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            // If the list is empty, this new node becomes the head
            head = newNode;
        } else {
            // Traverse to the end
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            // Link the new node at the end
            current.next = newNode;
        }
        size++;
    }

    // Checks if the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Returns the current size of the list
    public int size() {
        return size;
    }

    // Clears the list
    public void clear() {
        head = null;
        size = 0;
    }

    // Iterator implementation to make the list usable in for-each loops
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}
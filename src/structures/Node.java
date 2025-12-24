package structures;

// This class represents a single node in my list structures.
// It is generic <T> so I can store any type of data (Patient, Visit, etc.) in it.
public class Node<T> {
    public T data;      // The actual data stored in the node
    public Node<T> next; // Reference to the next node in the chain

    // Constructor to create a new node with data
    public Node(T data) {
        this.data = data;
        this.next = null; // Initially, it doesn't point to anything
    }
}
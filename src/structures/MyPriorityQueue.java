package structures;

import java.util.ArrayList;
import java.util.NoSuchElementException;

// My custom Priority Queue implementation using a Min-Heap logic.
// I used an ArrayList to represent the heap tree structure because it's easier to manage indexes.
// This is essential for the ER Triage system (processing critical patients first).
public class MyPriorityQueue<T extends Comparable<T>> {
    private ArrayList<T> heap;

    public MyPriorityQueue() {
        this.heap = new ArrayList<>();
    }

    // Adds a new element and ensures the heap property is maintained
    public void add(T data) {
        heap.add(data); // Add to the end
        bubbleUp(heap.size() - 1); // Move it up to its correct position
    }

    // Removes and returns the highest priority element (the root)
    public T poll() {
        if (isEmpty()) {
            throw new NoSuchElementException("Priority Queue is empty");
        }

        T result = heap.get(0); // The root is always the min (or max priority)
        T lastItem = heap.remove(heap.size() - 1); // Remove the last item

        if (!isEmpty()) {
            heap.set(0, lastItem); // Move last item to root
            bubbleDown(0); // Move it down to its correct position
        }

        return result;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    // Helper method to move an element up (used after insertion)
    private void bubbleUp(int index) {
        int parentIndex = (index - 1) / 2;

        // While current is smaller than parent (Min-Heap logic)
        while (index > 0 && heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    // Helper method to move an element down (used after removal)
    private void bubbleDown(int index) {
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;
        int smallest = index;

        // Check if left child is smaller
        if (leftChild < heap.size() && heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
            smallest = leftChild;
        }

        // Check if right child is smaller
        if (rightChild < heap.size() && heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
            smallest = rightChild;
        }

        // If simple swap is needed
        if (smallest != index) {
            swap(index, smallest);
            bubbleDown(smallest);
        }
    }

    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}
package structures;

import java.util.ArrayList;

public class MyPriorityQueue<T extends Comparable<T>> {
    private ArrayList<T> heap;

    public MyPriorityQueue(int capacity) {
        this.heap = new ArrayList<>(capacity);
    }

    public void add(T item) {
        heap.add(item);
        siftUp(heap.size() - 1);
    }

    public T poll() {
        if (isEmpty()) return null;
        T result = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return result;
    }

    // --- EKSİK OLAN VE HATAYI ÇÖZECEK METOD ---
    public T peek() {
        if (isEmpty()) return null;
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    private void siftUp(int index) {
        int parentIndex = (index - 1) / 2;
        while (index > 0 && heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    private void siftDown(int index) {
        int leftChild = 2 * index + 1;
        while (leftChild < heap.size()) {
            int rightChild = leftChild + 1;
            int smallest = leftChild;
            if (rightChild < heap.size() && heap.get(rightChild).compareTo(heap.get(leftChild)) < 0) {
                smallest = rightChild;
            }
            if (heap.get(index).compareTo(heap.get(smallest)) <= 0) {
                break;
            }
            swap(index, smallest);
            index = smallest;
            leftChild = 2 * index + 1;
        }
    }

    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}
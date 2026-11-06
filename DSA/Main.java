// Problem: Demonstrate insertion and deletion in a max heap.

import java.util.*;

class Heap {
    private int[] heap;
    private int size;
    private int capacity;

    public Heap(int capacity) {
        this.capacity = capacity;
        heap = new int[capacity];
        size = 0;
    }

    private int parentIndex(int i) {
        return (i - 1) / 2;
    }

    private int leftChildIndex(int i) {
        return 2 * i + 1;
    }

    private int rightChildIndex(int i) {
        return 2 * i + 2;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }

        heap[size] = value;
        int current = size;
        size++;

        
        while (current > 0 &&
               heap[current] > heap[parentIndex(current)]) {

            swap(current, parentIndex(current));
            current = parentIndex(current);
        }
    }

    private void heapify(int i) {
        int largest = i;
        int left = leftChildIndex(i);
        int right = rightChildIndex(i);

        if (left < size && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < size && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            heapify(largest);
        }
    }

    public int deleteMax() {
        if (size == 0) {
            throw new RuntimeException("Heap is empty");
        }

        int max = heap[0];

        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return max;
    }

    public void display() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Heap h = new Heap(10);

        h.insert(50);
        h.insert(30);
        h.insert(20);
        h.insert(60);
        h.insert(10);
        h.insert(40);

        System.out.println("Max Heap:");
        h.display();

        System.out.println("Deleted Max: " + h.deleteMax());

        System.out.println("Heap after deletion:");
        h.display();
    }
}
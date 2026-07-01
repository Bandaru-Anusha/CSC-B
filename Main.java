import java.util.*;

class MaxPriorityQueue<T extends Comparable<T>> {
    int noOfElements;
    T[] heap;

    // Constructor with capacity
    @SuppressWarnings("unchecked")
    MaxPriorityQueue(int capacity) {
        heap = (T[]) new Comparable[capacity];  // generic array creation workaround
        noOfElements = 0;
    }

    public void enqueue(T newEle) {
        if (noOfElements == heap.length) {
            System.out.println("Heap is full. Cannot insert new element.");
            return;
        }

        int newElePos = noOfElements++;
        int parent = (newElePos - 1) / 2;

        while (newElePos > 0 && newEle.compareTo(heap[parent]) > 0) {
            heap[newElePos] = heap[parent];
            newElePos = parent;
            parent = (newElePos - 1) / 2;
        }

        heap[newElePos] = newEle;
    }

    public T dequeue() {
        if (noOfElements <= 0) {
            System.out.println("Sorry, can't delete");
            return null;
        }

        T deleteEle = heap[0];
        heap[0] = heap[--noOfElements];

        int parent = 0;
        int child = 1;

        while (child < noOfElements) {
            if (child + 1 < noOfElements && heap[child + 1].compareTo(heap[child]) > 0) {
                child++;
            }

            if (heap[child].compareTo(heap[parent]) > 0) {
                T temp = heap[parent];
                heap[parent] = heap[child];
                heap[child] = temp;
                parent = child;
                child = parent * 2 + 1;
            } else {
                break;
            }
        }

        return deleteEle;
    }

    public void display() {
        for (int i = 0; i < noOfElements; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        MaxPriorityQueue<Integer> mp = new MaxPriorityQueue<>(10);

        mp.enqueue(40);
        mp.enqueue(50);
        mp.enqueue(60);
        mp.enqueue(80);

        mp.display();

        System.out.println("Deleted element is: " + mp.dequeue());
        mp.display();

        System.out.println("Deleted element is: " + mp.dequeue());
        mp.display();
    }
}

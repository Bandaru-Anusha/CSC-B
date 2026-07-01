import java.util.*;
class MaxPriorityQueue<T extends Comparable<T>> {
    int noOfElements;
    T[] heap;

    MaxPriorityQueue(T[] heap) {
        this.heap = heap;
        noOfElements = 0;
    }

    public void enqueue(T newEle) {
        int newElePos = noOfElements++;
        int parent = (newElePos - 1) / 2;

        while (newElePos > 0 && newEle.compareTo(heap[parent]) > 0) {
            heap[newElePos] = heap[parent];
            newElePos = parent;
            parent = (newElePos - 1) / 2;
        }

        heap[newElePos] = newEle;
    }

    public void dequeue() {
        if (noOfElements <= 0) {
            System.out.println("Sorry, can't delete");
            return;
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

        System.out.println("Deleted element is: " + deleteEle);
    }

    public void display() {
        for (int i = 0; i < noOfElements; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}
 class Main{
    public static void main(String[] args) {
        Integer[] hc = new Integer[10];
        MaxPriorityQueue<Integer> mp = new MaxPriorityQueue<>(hc);

        mp.enqueue(40);
        mp.enqueue(30);
        mp.enqueue(10);
        mp.enqueue(100);

        mp.display();
        mp.dequeue();
        mp.display();
        mp.dequeue();
        mp.display();
		}
}

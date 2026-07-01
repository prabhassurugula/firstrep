import java.util.Collections;
import java.util.PriorityQueue;

public class MaxHeapPQ{
    public static void main(String[] args) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(10);
        maxHeap.add(5);
        maxHeap.add(30);
        maxHeap.add(20);
        maxHeap.add(15);
        System.out.println("Elements in Max-Heap Priority Queue: " + maxHeap);
        System.out.println("\nPolling elements from Max-Heap:");
        while (!maxHeap.isEmpty()) {
            System.out.println(maxHeap.poll());    
        }
    }
}

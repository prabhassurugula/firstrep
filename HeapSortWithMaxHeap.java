import java.util.Collections;
import java.util.PriorityQueue;

public class HeapSortWithMaxHeap {
    public static void heapSort(int[] arr) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            maxHeap.add(num);
        }
        int index = 0;
        while (!maxHeap.isEmpty()) {
            arr[index++] = maxHeap.poll();
        }
    }
    public static void main(String[] args) { 
        int[] arr = {12, 3, 19, 6, 15, 8, 5};
        System.out.println("Original Array:");
        for (int num : arr) {
            System.out.print(num + " "); 
        }
        heapSort(arr);
        System.out.println("\n\nSorted Array (Descending Order):");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

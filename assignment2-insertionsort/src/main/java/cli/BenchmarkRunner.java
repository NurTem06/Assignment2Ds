package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int size = 1000;
        if (args.length > 0) size = Integer.parseInt(args[0]);
        int[] array = generateRandomArray(size);
        PerformanceTracker tracker = new PerformanceTracker();
        InsertionSort sorter = new InsertionSort(tracker);
        long start = System.nanoTime();
        sorter.sort(array);
        long end = System.nanoTime();
        System.out.println("Array sorted: " + isSorted(array));
        System.out.println("Execution time: " + (end - start) / 1_000_000.0 + " ms");
        System.out.println(tracker);
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = random.nextInt(size);
        return arr;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) if (arr[i - 1] > arr[i]) return false;
        return true;
    }
}

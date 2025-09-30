package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {
    private final PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            tracker.incrementArrayAccesses();
            int pos = binarySearch(arr, key, 0, i - 1);
            int j = i - 1;
            while (j >= pos) {
                tracker.incrementArrayAccesses();
                arr[j + 1] = arr[j];
                tracker.incrementArrayAccesses();
                tracker.incrementSwaps();
                j--;
            }
            arr[pos] = key;
            tracker.incrementArrayAccesses();
        }
    }

    private int binarySearch(int[] arr, int key, int low, int high) {
        while (low <= high) {
            tracker.incrementArrayAccesses();
            int mid = low + (high - low) / 2;
            tracker.incrementComparisons();
            if (arr[mid] == key) return mid + 1;
            else if (arr[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return low;
    }
}

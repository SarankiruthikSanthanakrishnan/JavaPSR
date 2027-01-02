package Day17;

import java.util.Arrays;

public class Quick {

    static void sort(int[] numbers) {
        sort(numbers, 0, numbers.length - 1);
    }

    private static void sort(int[] numbers, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(numbers, low, high);
        sort(numbers, low, pivotIndex - 1);
        sort(numbers, pivotIndex + 1, high);
    }

    // Place the last value as the pivot and return its final sorted position.
    private static int partition(int[] numbers, int low, int high) {
        int pivot = numbers[high];
        int smallerEnd = low - 1;

        for (int current = low; current < high; current++) {
            if (numbers[current] <= pivot) {
                smallerEnd++;
                swap(numbers, smallerEnd, current);
            }
        }

        swap(numbers, smallerEnd + 1, high);
        return smallerEnd + 1;
    }

    private static void swap(int[] numbers, int first, int second) {
        int temporary = numbers[first];
        numbers[first] = numbers[second];
        numbers[second] = temporary;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 7, 8, 9, 1, 5};
        sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));
    }
}

/*
 * Complexity:
 * Best- and average-case time: O(n log n). When partitions are reasonably
 * balanced, there are about log2(n) levels and each level's partitions examine
 * a total of n values, giving n * log2(n) work.
 * Worst-case time: O(n^2). This implementation always chooses the last value
 * as pivot; already sorted input can therefore create partitions of sizes
 * n - 1 and 0. The comparisons then total (n - 1) + ... + 1 = n(n - 1) / 2.
 * Auxiliary space: O(log n) on average for recursion, but O(n) in the worst
 * case when the unbalanced partitions create a recursion chain of depth n.
 * Partitioning rearranges the array in place and this implementation is not
 * stable.
 */

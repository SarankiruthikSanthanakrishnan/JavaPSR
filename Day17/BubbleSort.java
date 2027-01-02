package Day17;

import java.util.Arrays;

class BubbleSort {
    public static void main(String[] args) {

        int[] arr = { 5, 3, 8, 1, 2 };

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
/*
 * Complexity:
 * Best-case time: O(n). An already sorted array needs one pass of n - 1
 * comparisons, then the no-swap check stops the algorithm.
 * Average- and worst-case time: O(n^2). In the worst case, passes compare
 * (n - 1) + (n - 2) + ... + 1 pairs = n(n - 1) / 2, which grows quadratically.
 * Auxiliary space: O(1), because swapping is done in place with one temporary
 * variable. The algorithm is stable because equal values are not swapped.
 */

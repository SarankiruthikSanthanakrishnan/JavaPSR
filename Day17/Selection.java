package Day17;

import java.util.Arrays;

class Selection {
    public static void main(String[] args) {

        int[] arr = { 5, 3, 8, 1, 2 };

        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap elements
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }
}

/*
 * Complexity:
 * Best-, average-, and worst-case time: O(n^2). For each position, the inner
 * loop searches the unsorted suffix. The comparison count is always
 * (n - 1) + (n - 2) + ... + 1 = n(n - 1) / 2, regardless of input order.
 * Auxiliary space: O(1), because selection sort swaps values in the input
 * array and uses only a fixed number of local variables. It performs at most
 * n - 1 swaps, but its comparisons still grow quadratically. It is not stable.
 */

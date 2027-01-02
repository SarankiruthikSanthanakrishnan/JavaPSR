package Day17;

import java.util.Arrays;

class Insertion {
    public static void main(String[] args) {

        int[] arr = { 5, 3, 8, 1, 2 };

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];

            int j = i - 1;

            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];

                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println(Arrays.toString(arr));
    }
}

/*
 * Complexity:
 * Best-case time: O(n). If the array is already sorted, the inner while loop
 * fails immediately for each of the n - 1 values, giving n - 1 comparisons.
 * Average- and worst-case time: O(n^2). In reverse order, the value at index i
 * shifts across i earlier values. The total shifts are 1 + 2 + ... + (n - 1)
 * = n(n - 1) / 2, which grows quadratically; average input also needs a
 * quadratic number of comparisons and shifts.
 * Auxiliary space: O(1), because the sort uses only a value and indexes and
 * rearranges the input array in place. The algorithm is stable.
 */

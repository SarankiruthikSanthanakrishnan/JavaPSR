package Day17;

import java.util.Arrays;

class MergeSort {

    static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            // Divide left portion
            mergeSort(arr, left, mid);

            // Divide right portion
            mergeSort(arr, mid + 1, right);

            // Merge both portions
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy elements into left array
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        // Copy elements into right array
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;

        // Compare and merge
        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        // Copy remaining left elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy remaining right elements
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        int[] arr = { 8, 3, 1, 7, 4, 9, 2, 6 };

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}

/*
 * Complexity:
 * Best-, average-, and worst-case time: O(n log n). Each recursion level
 * divides the input into halves, creating about log2(n) levels. At every
 * level, merging examines and copies all n values, so total work is
 * n * log2(n).
 * Auxiliary space: O(n) for the temporary array used to merge values, plus
 * O(log n) recursive call-stack space. The n-sized temporary array dominates,
 * so total auxiliary space is O(n). This merge chooses the left value first
 * on ties, making the algorithm stable.
 */

package Day17;

public class BinarySearch {

    // The array must be sorted in ascending order.
    static int search(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (numbers[middle] == target) {
                return middle;
            } else if (numbers[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10, 12};
        int target = 10;
        int index = search(numbers, target);

        if (index >= 0) {
            System.out.println(target + " found at index " + index);
        } else {
            System.out.println(target + " was not found");
        }
    }
}

/*
 * Complexity:
 * Best-case time: O(1), when the target is the middle element on the first check.
 * Average- and worst-case time: O(log n). Each check discards half of the
 * remaining search range, so after k checks at most n / 2^k elements remain.
 * The search ends when n / 2^k is at most 1, which gives k about log2(n).
 * Auxiliary space: O(1), because the iterative search stores only a few indexes.
 */

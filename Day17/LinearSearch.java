package Day17;

public class LinearSearch {

    static int search(int[] numbers, int target) {
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] == target) {
                return index;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = { 18, 7, 25, 4, 12 };
        int target = 4;
        int index = search(numbers, target);

        if (index >= 0) {
            System.out.println(target + " found at index " + index);
        } else {
            System.out.println(target + " was not found");
        }
    }}

    /*
     * Complexity:
     * Best-case time: O(1), when the first element is the target.
     * Average- and worst-case time: O(n). The worst case checks all n elements
     * (when the target is last or absent); for a target at a uniformly random
     * position, the average is about (n + 1) / 2 checks. Both grow linearly.
     * Auxiliary space: O(1), because the loop uses only an index and does not
     * allocate storage proportional to the input.
     */
    

    
    
        
            
        
    

    
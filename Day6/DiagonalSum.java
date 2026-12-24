package Day6;

public class DiagonalSum {
    public static int sumOfDiagonals(int[][] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i][i];
            sum += a[i][a.length - 1 - i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[][] a = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int sum = sumOfDiagonals(a);
        System.out.println("Sum of diagonals: " + sum);
    }

}

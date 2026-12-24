package Day6;

public class MatrixMul {
    public static void main(String[] args) {
        int[][] a = {
                { 1, 2 },
                { 3, 4 },
                { 5, 6 }
        };
        int[][] b = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };
        int[][] c = new int[3][2];

        if (a[0].length != b.length) {
            System.out.println("Matrices cannot be multiplied due to incompatible dimensions.");
            return;
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                c[i][j] = a[i][j] * b[j][i];
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }

}

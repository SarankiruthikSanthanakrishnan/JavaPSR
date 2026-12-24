package Day6;

public class HallowSum {
    public static void main(String[] args) {
        int[][] a = {
                { 11, 22, 33 },
                { 10, 30, 40 },
                { 50, 66, 77 } };
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (i == 0 || i == a.length || j == 0 || j == a[0].length) {
                    sum = sum + a[i][j];

                }
            }
        }
        System.out.println(sum);
    }

}

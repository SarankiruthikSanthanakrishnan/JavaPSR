package Day7;

import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {
        String str;
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();
        int k = sc.nextInt();
        k = k % str.length();
        // Left Rotation
        System.out.print(str.substring(k) + str.substring(0, k));
        System.out.println();
        // Right Rotation
        System.out.print(str.substring(str.length() - k) + str.substring(0, str.length() - k));
        /*
         * program
         * rogramp
         * ogrampr
         * grampro
         * ramprog
         * amprogr
         * mprogra
         * program
         */

        sc.close();
    }
}

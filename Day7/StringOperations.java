package Day7;

import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        String str = " Hello, World!";
        String str2 = "Morning";
        String str3 = " Good";

        Scanner sc = new Scanner(System.in);

        // str2 = sc.nextLine();
        // System.out.println(str2);

        System.out.print(str.toLowerCase());
        System.out.print(str.toUpperCase());
        System.out.print(str.length());
        System.out.print(str.trim());
        // System.out.print(str.substring(2, 7));
        System.out.print(str.substring(13));
        System.out.print(str3.concat(str2));

    }
}

package Day7;

import java.util.Scanner;

class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the name : ");
        String n = sc.nextLine();

        String k = "";
        for (int i = (n.length() - 1); i >= 0; i--) {
            char a = n.charAt(i);
            k = k + a;
        }
        if (k.equalsIgnoreCase(n)) {
            System.out.print("it is a palindrome");
        } else
            System.out.print("its not a palindrome");
        sc.close();
    }
}

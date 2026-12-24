package Day3;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int length = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            if (digit == 0) {
                length++;
            }
            length++;
            num /= 10;
        }
        System.out.println("Reversed number: " + reversed);
        System.out.println("Number of digits: " + length);
    }
}

package Day3;

import java.util.Scanner;

public class Vault {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        int steps = 0;

        while (n > 9) {

            long temp = n;
            long sum = 0;
            int sign = 1;

            while (temp > 0) {

                long digit = temp % 10;

                sum = sum + (digit * sign);

                sign = sign * -1;

                temp = temp / 10;
            }

            n = Math.abs(sum);
            steps++;
        }

        System.out.println(n);
        System.out.println(steps);

        sc.close();
    }
}

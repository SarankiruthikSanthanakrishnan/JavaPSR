/** The factorial of a number is the product of all positive integers less than or equal to that number. */
package Day3;

import java.util.Scanner;

public class Factorial {
      public static void main(String[] args) {
      System.out.println("Enter a  Number : ");
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      System.out.println("Factorial of "+a+" is :"+factorial(a));
      sc.close();
      }

      public static int factorial(int n){
            if(n == 0 || n == 1){
                  return 1;
            }
            return n * factorial(n-1);
      }
}

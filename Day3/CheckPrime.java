/** A prime number is a natural number greater than 1 that has no positive divisors other than 1 and itself. eg:2 */
package Day3;

import java.util.Scanner;

public class CheckPrime {
  public static void main(String[] args){
    int num,count=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a Number : ");
    num = sc.nextInt();
    for(int i=1;i<=num;i++){
        if(num%i == 0){
            count++;
        }
    }
    if(count==2){
        System.out.print(num+" is a Prime Number");
    }
    else{
        System.out.print(num+" is not a Prime Number");
    }

    sc.close();
    }
}


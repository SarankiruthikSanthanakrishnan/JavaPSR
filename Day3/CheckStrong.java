/* A strong number is a number where the sum of the factorial of its digits is equal to the number itself. Eg: 145 = 1! + 4! + 5! */
package Day3;

import java.util.Scanner;

public class CheckStrong {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);

    System.out.print("Enter a number :");
    int num=sc.nextInt();
    int temp=num,sum=0;
    while(temp>0){
    int digit=temp%10;
    sum+= Factorial.factorial(digit);
    temp=temp/10;


    }
    if(sum==num){
        System.out.print("is a strong number");
    }
    else{
        System.out.print("is not a strong number");
    }
    sc.close();
}


}

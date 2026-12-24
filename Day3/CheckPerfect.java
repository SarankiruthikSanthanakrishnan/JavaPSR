/* The Perfect Number is Number which will give the same result when its divisors are added together. eg: 6 = 1 + 2 + 3
28 = 1 + 4 + 7 + 2 + 14  */

package Day3;

import java.util.Scanner;

public class CheckPerfect {
    public static void main(String[]args)
    {
        int sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum+=i;
            }

            }
            if(sum==num){
                System.out.print("Is a perfect number" );

            }
            else{
                System.out.print("Not a perfect ");
        }



    }


}

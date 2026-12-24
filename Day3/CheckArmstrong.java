/* An Armstrong number is a number that is equal to the sum of its own digits each raised to the power of the number of digits. Eg: 153 = 1^3 + 5^3 + 3^3 */

package Day3;

import java.util.Scanner;

public class CheckArmstrong {
    public static void main(String[] args){
        int num,temp,sum=0;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        temp = num;
        int len = String.valueOf(temp).length();
        while(temp>0){
            int digit = temp % 10;
            sum += (int) Math.pow(digit,len);
            temp= temp / 10;
        }
        // while(orginal>0){
        //     int digit = orginal % 10;
        //     sum += (int) Math.pow(digit,len);
        //     orginal = orginal/10;
        // }
        if(num == sum){
            System.out.print(num+" is a Armstrong Number");
        }
        else{
            System.out.print(num+" is not a Armstrong Number");
        }
        sc.close();
    }

}

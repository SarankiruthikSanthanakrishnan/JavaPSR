package Day3;

import java.util.Scanner;

public class TrianglePattern {
    public static void main(String[] args) {
        
 
     Scanner sc = new Scanner(System.in);
        int a;
        System.out.println("Enter a Number : ");
        a= sc.nextInt();
        for(int i=a;i>=0;i--){
            for(int s=0;s<=a-i;s++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
        sc.close();
    }
}

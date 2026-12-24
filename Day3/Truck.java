package Day3;

import java.util.Scanner;

public class Truck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int mainTank = sc.nextInt();
        int additionalTank = sc.nextInt();
        int mileage = sc.nextInt();
        int D = sc.nextInt();

        int distance = 0;
        int fuelUsed = 0;

        while (mainTank > 0 && distance < D) {

            mainTank--;
            fuelUsed++;

            distance += mileage;

            // Check whether 5 litres have been used
            if (fuelUsed == 5) {

                if (additionalTank > 0) {
                    mainTank++;
                    additionalTank--;
                }

                fuelUsed = 0;
            }
        }

        // Distance must not exceed the route limit
        if (distance > D) {
            distance = D;
        }

        System.out.println(distance);

        sc.close();
    }
}

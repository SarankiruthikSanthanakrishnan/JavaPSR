package Day8;

import java.util.Random;
import java.util.Scanner;

public class GenUsername {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str;
        str = sc.nextLine();
        String[] name = str.split("@");
        Random rand = new Random();
        int randNum = rand.nextInt(10000 - 1 + 1);
        String randString = String.valueOf(randNum);
        System.out.print("String Input " + str + " Random" + randNum + " Name" + name[0] + "String " + randString);
        String finalUsername = name[0].concat(randString);
        System.out.print("Final username" + finalUsername);
    }
}

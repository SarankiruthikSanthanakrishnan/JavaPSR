
import java.util.Scanner;

public class OddorEven {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Enter a Number ");
        int x = a.nextInt();
        if (x % 2 == 0) {
            System.out.println(x + " is a even number ");
        } else {
            System.out.println(x + " is a odd number");
        }
        a.close();

    }
}

package Day5;

public class Swap {
    public static void main(String[] args) {
        int a = 10, b = 20;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        a = a + b; // 30
        b = a - b; // 10
        a = a - b; // 20

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}

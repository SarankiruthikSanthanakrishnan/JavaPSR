package Day13;

class DivideZero extends Exception {
    public DivideZero() {
        super("Division by zero is not allowed.");
    }
}

public class DivideByZero {
    public static void main(String[] args) {
        int a = 10, b = 0;
        try {
            if (b == 0) {
                throw new DivideZero();
            }
            int c = a / b;
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) {
            System.out.println(e.getCause());
        } catch (DivideZero e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("This block is always executed.");
        }

    }
}

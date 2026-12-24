import java.util.Scanner;

class Process {

    private String pin;
    private final String CustomerPin = "1234";
    private double balance = 5000.00;
    private boolean isValid = false;

    Process(String pin) {
        this.pin = pin;
    }

    public void isAccess() {
        if (pin.equals(CustomerPin)) {
            isValid = true;
        } else {
            System.out.println("Invalid Pin!");
        }
    }

    public void getBalance() {
        if (isValid) {
            System.out.print("The Available Balance :" + balance);
        }

    }

    public void deposit(double amount) {

        if (isValid) {
            if (amount > 0) {
                balance += amount;
                System.out.println("The " + amount + " is Depositted to your 	Account");
                System.out.println("The Available Balance :" + balance);
            } else {
                System.out.println("Amount Should be Positive");
            }
        }
    }

    public void withdraw(double amount) {
        if (isValid) {
            if (amount > 0) {
                if (balance > amount) {
                    balance -= amount;
                    getBalance();

                } else {
                    System.out.println("Insuffcient balance");
                }
            } else {
                System.out.println("Amount is not negative");
            }
        }

    }
}

public class AtmMachine {

    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.print("Enter PIN: ");
        String pin = a.nextLine();
        System.out.print("Enter Amount: ");
        double amount = a.nextDouble();

        Process ps = new Process(pin);
        ps.isAccess();
        ps.withdraw(amount);

        a.close();
    }
}

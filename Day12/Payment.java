
package Day12;

interface Bank {
    void deposit(double amount);

    void withdraw(double amount);

    double getBalance();
}

interface User {
    void displayUserInfo();
}

class Customer implements User {
    private String name;
    private int age;

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void displayUserInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class SBI implements Bank, User {
    private double balance;
    private String name;
    private int age;

    public SBI(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void displayUserInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Payment {
    public static void main(String[] args) {

        Bank b1 = new SBI("John Doe", 30, 10000);

        User u1 = new Customer("John Doe", 30);

        u1.displayUserInfo();

        b1.deposit(5000);
        b1.withdraw(2000);

        System.out.println("Balance: " + b1.getBalance());
    }
}

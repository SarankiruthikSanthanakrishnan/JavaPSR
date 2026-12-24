package Day11;

class Bank {
    void display() {
        System.out.println("Bank");
    }
}

class Payment {
    void payment() {
        System.out.println("Payment");
    }
}

// Compilation Error
class GPay extends Bank, Payment {
}

public class MultipleInheritance {

}

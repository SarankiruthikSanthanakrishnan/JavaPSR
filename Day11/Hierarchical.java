package Day11;

class Bank {
    void balance() {
        System.out.println("Bank Balance");
    }
}

class GPay extends Bank {
    void upiPayment() {
        System.out.println("UPI Payment");
    }
}

class DebitCard extends Bank {
    void cardPayment() {
        System.out.println("Card Payment");
    }
}

public class Hierarchical {

}

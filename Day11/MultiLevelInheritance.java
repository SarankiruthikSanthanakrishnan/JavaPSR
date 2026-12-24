package Day11;

class Bank {
    void bank() {
        System.out.println("Bank");
    }
}

class DebitCard extends Bank {
    void card() {
        System.out.println("Debit Card");
    }
}

class GPay extends DebitCard {
    void upi() {
        System.out.println("GPay");
    }
}

public class MultiLevelInheritance {

}

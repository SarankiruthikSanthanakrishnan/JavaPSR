package Day13;

class AgeException extends Exception {
    public AgeException() {
        super("Age must be 18 or above to vote.");
    }
}

public class VoteCheck {
    static void checkVote(int age) throws AgeException {
        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            throw new AgeException();
        }

    }

    public static void main(String[] args) {
        try {
            checkVote(17);
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }

    }
}

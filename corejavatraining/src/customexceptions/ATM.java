package customexceptions;
class CardExpiredException extends Exception {
    CardExpiredException(String msg) {
        super(msg);
    }
}

public class ATM {
    public static void main(String[] args) {
        int cardYear = 2024;
        int currentYear = 2026;

        try {
            if (cardYear < currentYear) {
                throw new CardExpiredException(
                    "ATM card has expired!"
                );
            }

            System.out.println("Transaction allowed.");
        }
        catch (CardExpiredException e) {
            System.out.println(e.getMessage());
        }
    }
}


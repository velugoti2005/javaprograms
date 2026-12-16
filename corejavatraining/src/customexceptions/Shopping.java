package customexceptions;

class InsufficientStockException extends Exception {
    InsufficientStockException(String msg) {
        super(msg);
    }
}

public class Shopping {
    public static void main(String[] args) {
        int availableStock = 10;
        int requestedQuantity = 15;

        try {
            if (requestedQuantity > availableStock) {
                throw new InsufficientStockException(
                    "Insufficient stock available!"
                );
            }

            System.out.println("Order placed successfully.");
        }
        catch (InsufficientStockException e) {
            System.out.println(e.getMessage());
        }
    }
}


package customexceptions;
class Product{
	int productId;
	String productName;
	int price;
	int quantity;
	public Product(int productId,String productName,int price,int quantity)
	{
		this.productId=productId;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}
}
class InvalidProductException extends Exception{
	public InvalidProductException(String msg)
	{
		super(msg);
	}
}
class InsufficientStockException extends Exception{
	public InsufficientStockException(String msg)
	{
		super(msg);
	}
}
class ProductNotFoundException extends Exception{
	public ProductNotFoundException(String msg)
	{
		super(msg);
	}
}
class Inventory{
	Product[] products=new Product[5];
	int count=0;
	public void addProduct(Product p) throws InvalidProductException
	{
		if(p.price<=0)
		{
			throw new InvalidProductException("Price must be greater than zero!");
		}
		if(p.quantity<0)
		{
			throw new InvalidProductException("Quantity cannot be negative");
		}
		for (int i = 0; i < count; i++) {
            if (products[i].productId == p.productId) {
                throw new InvalidProductException("Duplicate Product ID!");
            }
        }
		if (count == products.length) {
            throw new InvalidProductException("Inventory is Full!");
        }

        products[count] = p;
        count++;

        System.out.println("Product Added Successfully!");
    }
	public void sellProduct(int productId, int quantity)
            throws ProductNotFoundException, InsufficientStockException {

        for (int i = 0; i < count; i++) {

            if (products[i].productId == productId) {

                if (quantity <= 0) {
                    throw new InsufficientStockException(
                            "Requested quantity must be greater than zero!");
                }

                if (quantity > products[i].quantity) {
                    throw new InsufficientStockException(
                            "Insufficient Stock! Requested Quantity: "
                                    + quantity + ", Available Quantity: "
                                    + products[i].quantity);
                }

                products[i].quantity -= quantity;

                System.out.println("\nProduct Sold Successfully!");
                System.out.println("Sold Quantity: " + quantity);
                System.out.println("Remaining Stock: "
                        + products[i].quantity);

                return;
            }
        }

        throw new ProductNotFoundException("Product ID " + productId
                + " not found!");
    }
	 public void displayProducts() {

	        System.out.println("\n----- Product Inventory -----");

	        for (int i = 0; i < count; i++) {
	            System.out.println(products[i].productId + "\t"
	                    + products[i].productName + "\t"
	                    + products[i].price + "\t"
	                    + products[i].quantity);
	        }
	    }

	}

public class PIM {
	  public static void main(String[] args) {

	        Inventory inventory = new Inventory();

	        try {
	            Product p1 = new Product(101, "Laptop", 45000, 10);
	            Product p2 = new Product(102, "Mouse", 500, 20);
	            Product p3 = new Product(103, "Keyboard", 1200, 15);

	            inventory.addProduct(p1);
	            inventory.addProduct(p2);
	            inventory.addProduct(p3);

	            System.out.println("\nProduct ID: " + p1.productId);
	            System.out.println("Product Name: " + p1.productName);
	            System.out.println("Price: " + p1.price);
	            System.out.println("Quantity: " + p1.quantity);

	            inventory.sellProduct(101, 3);

	            // Demonstrating InsufficientStockException
	            inventory.sellProduct(101, 10);

	        } catch (InvalidProductException e) {
	            System.out.println("Error: " + e.getMessage());

	        } catch (InsufficientStockException e) {
	            System.out.println("\nError: " + e.getMessage());

	        } catch (ProductNotFoundException e) {
	            System.out.println("Error: " + e.getMessage());

	        } finally {
	            inventory.displayProducts();
	        }
	    }

}

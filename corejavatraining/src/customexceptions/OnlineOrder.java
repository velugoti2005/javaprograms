package customexceptions;

public class OnlineOrder {
	static int stock=100;
	public static void stockChecking(int quantity)
	{
		if(stock<quantity)
		{
			throw new OutOfStockException("stock is not available");
		}
		System.out.println("Orderplaced Successfully")
	}

}

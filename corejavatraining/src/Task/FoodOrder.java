package Task;

public class FoodOrder {
	int Order_Id;
	String Restaurant_Name;
	String Food_Item;
	String Address;
	public FoodOrder()
	{
		this("Chicken Biryani","Hyderabad");
		System.out.println("Food Order Started");
		
	}
	public FoodOrder(String Food_Item,String Address)
	{
		this(1001,"paradise");
		this.Food_Item=Food_Item;
		this.Address=Address;
	}
	public FoodOrder(int Order_Id,String Restaurant_Name) {
		this.Order_Id=Order_Id;
		this.Restaurant_Name=Restaurant_Name;
	}
	void display()
	{
		System.out.println("Order_Id:"+Order_Id);
		System.out.println("Restaurant:"+Restaurant_Name);
		System.out.println("Food Item:"+Food_Item);
		System.out.println("Delivery Address:"+Address);
	}
	public static void main(String[] args) {
		FoodOrder fo=new FoodOrder();
		fo.display();
		
	}

}

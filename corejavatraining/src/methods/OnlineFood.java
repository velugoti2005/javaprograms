package methods;

public class OnlineFood {
	int Order_ID;
	String Customer_Name;
	String Restaurant_Name;
	String Food_Item;
	int Quantity;
	double Price_per_Item;
    public OnlineFood(int Order_ID,String Customer_Name,String Restaurant_Name,String Food_Item,int Quantity,double Price_per_Item)
    {
    	this.Order_ID=Order_ID;
    	this.Customer_Name=Customer_Name;
    	this.Restaurant_Name=Restaurant_Name;
    	this.Food_Item=Food_Item;
    	this.Quantity=Quantity;
    	this.Price_per_Item=Price_per_Item;
    }
    public double calcBill()
    {
    	return Quantity*Price_per_Item;
    }
    public double applydiscount()
    {
    	double bill=calcBill();
    	if(bill>1000)
    	{
    		bill=bill-(bill*0.15);
    	}
    	return bill;
    }
    public double deliveryCharge()
    {
    	if(calcBill()<500)
    	{
    		return 50;
    	}
    	else
    	{
    		return 0;
    	}
    }
    public void  displayFinalBill()
    {
    	System.out.println("Food Order Details");
    	System.out.println("OrderId:"+Order_ID);
    	System.out.println("CustomerName:"+Customer_Name);
    	System.out.println("Restaurant Name:"+Restaurant_Name);
    	System.out.println("Food Item:"+Food_Item);
    	System.out.println("Food Quantity:"+Quantity);
    	System.out.println("Price per Item:"+Price_per_Item);
    	System.out.println("Total Bill:"+calcBill());
    	System.out.println("Discount:"+(calcBill()-applydiscount()));
    	System.out.println("Delivery charge:"+deliveryCharge());
    	double finalBill=applydiscount()+deliveryCharge();
    	System.out.println("Final Bill is:"+finalBill);
    }
	public static void main(String[] args) {
		OnlineFood of=new OnlineFood(101, "Rahul", "Dominos", "Pizza", 2, 600);
		OnlineFood of1=new OnlineFood(102, "Priya", "KFC", "Burger", 2, 200);
		OnlineFood of2=new OnlineFood(103, "Amit", "Subway", "Sandwich", 2, 300);
		of.displayFinalBill();
		of1.displayFinalBill();
		of2.displayFinalBill();
		
		
	}

}

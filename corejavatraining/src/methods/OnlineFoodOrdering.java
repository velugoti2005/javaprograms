package methods;
import java.util.*;
public class OnlineFoodOrdering {
	String items[]= {"Dosa- 50","Biryani- 300","CurdRice- 150","PaniPuri- 100","Maggiee- 70"};
	Scanner in = new Scanner(System.in);
	 double totalBill;
     double discount;
     double finalBill;
      String itemName;
	public void displayMenu()
	{
		System.out.println("------Food Menu-------");
		for(int i=0;i<items.length;i++)
		{
			System.out.println((i+1)+". "+items[i]+" ");
		}
			System.out.println("Enter your choice(1-5):");
			int choice = in.nextInt();
		
			switch(choice)
			{
			case 1:
				itemName="Dosa";
				totalBill=calcBill(1,50);
				break;
			case 2:
				itemName="Biryani";
				totalBill=calcBill(1,300);
				break;
			case 3:
				itemName="CurdRice";
				totalBill=calcBill(1,150);
				break;
			case 4:
				itemName="Panipuri";
				totalBill=calcBill(1,100);
				break;
			case 5:
				itemName="Maggiee";
				totalBill=calcBill(1,70);
				break;
			default:
					System.out.println("Invalid Choice");
					return;
			}
			System.out.println("Enter quantity");
			int quantity=in.nextInt();
			double price =totalBill;
			totalBill=calcBill(quantity,price);
		}
	
	public double calcBill(int quantity,double price) {
		return quantity*price;
	}
	public double discount1(double Bill)
	{
		if(Bill>=1000)
		{
			discount= Bill*0.10;
		}
		else
		{
			discount= 0;
		}
		return discount;
	}
	public void printBill()
	{
		discount=discount1(totalBill);
		finalBill=totalBill-discount;
		System.out.println("Food Item:"+itemName);
		System.out.println("TotalBill:"+totalBill);
		System.out.println("Discount:"+discount);
		System.out.println("Final Bill:"+finalBill);
		
		
	}
	
	public static void main(String[] args) {
		OnlineFoodOrdering f= new OnlineFoodOrdering();
		f.displayMenu();
		f.printBill();
		
	}

}

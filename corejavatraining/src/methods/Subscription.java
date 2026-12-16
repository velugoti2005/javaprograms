package methods;

public class Subscription{
	int User_ID;
	String User_Name;
	String Platform_Name;
	double Subscription_Plan;
	double Monthly_Price;
	int Months;
	public Subscription(int User_ID,String User_Name,String Platform_Name,double Subscription_Plan,double Monthly_Price,int Months)
	{
		this.User_ID=User_ID;
		this.User_Name=User_Name;
		this.Platform_Name=Platform_Name;
		this.Subscription_Plan=Subscription_Plan;
		this.Monthly_Price=Monthly_Price;
		this.Months=Months;
	}
	public double subscriptionAmount()
	{
		return Monthly_Price*Months;
	}
	public double discount()
	{
		if(Months==12)
		{
			return subscriptionAmount()*0.20;
		}
			return 0;
	}
	public double calculateGST() {
        double amountAfterDiscount =
            subscriptionAmount() - discount();

        return amountAfterDiscount * 0.18;
    }
	void displayDetails() {

        double totalAmount = subscriptionAmount();
        double discount = discount();
        double afterDiscount = totalAmount - discount;
        double gst = calculateGST();
        double finalAmount = afterDiscount + gst;

        System.out.println("\n------ Subscription Details ------");

        System.out.println("User ID: " + User_ID);
        System.out.println("User Name: " + User_Name);
        System.out.println("Platform Name: " + Platform_Name);
        System.out.println("Subscription Plan: " + Subscription_Plan);
        System.out.println("Monthly Price: Rs." + Monthly_Price);
        System.out.println("Number of Months: " + Months);

        System.out.printf("Subscription Amount: Rs.%.2f%n", totalAmount);
        System.out.printf("Promotional Discount: Rs.%.2f%n", discount);
        System.out.printf("Amount After Discount: Rs.%.2f%n", afterDiscount);
        System.out.printf("GST (18%%): Rs.%.2f%n", gst);
        System.out.printf("Final Payable Amount: Rs.%.2f%n", finalAmount);
    }


	public static void main(String[] args) {
		Subscription s=new Subscription(101,"Nag","Hotstar",499,499,12);
		Subscription s2 = new Subscription(102, "Priya", "Amazon Prime", 299, 299, 6);

	        Subscription s3 = new Subscription(103, "Arun", "Hotstar", 899, 899, 12);
	        s.displayDetails();
	        s2.displayDetails();
	        s3.displayDetails();
	}

}

package exercise;
import java.util.Scanner;
public class Practice {
	public static void main(String[] args)
	{
		//Eligibility for Loan
		/*
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Age:");
		int age =  in.nextInt();
		System.out.println("Enter Monthly Salary:");
		long salary = in.nextLong();
		if(age>=21 && salary>=25000)
		{
			System.out.println("Your are eligible to take Loan");
		}
		else 
		{
			System.out.println("You are Not Eligible to take loan");
		}
		*/
		
		//Movie Ticket Eligibility
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = in.nextInt();
		if(age>=18)
		{
			System.out.println("You are Eligible to watch the Movie");
		}
		else
		{
			System.out.println("You are Not eligible to watch the Movie");
		}*/
		
		//Discount
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Bill amount:");
		long n = in.nextLong();
		if(n>5000)
		{
			double d = n*0.10;
			System.out.println(n-d);
		}
		else
		{
			System.out.println(n);
		}*/
		
		//Mobile Recharge
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Recharge Amount:");
		int amount=in.nextInt();
		if(amount>299)
		{
			System.out.println("You will get 2GB add on");
		}
		else
		{
			System.out.println("No Offer");
		}*/
		
		//Speed Of Vehicle
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Speed of the Vehicle:");
		int speed = in.nextInt();
		if(speed >80)
		{
			System.out.println("OverSpeeding Fine");
		}
		else 
		{
			System.out.println("Drive Safely");
		}*/
		
		//College Application
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter 12th marks:");
		int marks = in.nextInt();
		System.out.println("Enter rank:");
		 long rank= in.nextLong();
		if(marks>=60 && rank<=1000)
		{
			System.out.println("Your Application was Selected");
		}
		else
		{
			System.out.println("Your Application is Rejected");
		}*/
		
		//Online Delivery
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Order Amount:");
		int amount = in.nextInt();
		System.out.println("Are you Premium Member?");
		boolean b = in.nextBoolean();
		if(amount>=500)
		{
		if(b==true)
		{
			System.out.println("You will get Free Delivery");
		}
		else
		{
			System.out.println("Delivery charge is 50Rs.");
		}
		}
		else
		{
		System.out.println("Delivery charge is 50Rs.");
		}*/
		
		//Credit Card Approval
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Salary:");
		long salary = in.nextLong();
		System.out.println("Enter Credit Score:");
		int creditscore = in.nextInt();
		System.out.println("Enter Age:");
		int age =in.nextInt();
		if(salary>=40000)
		{
			if(creditscore>=750)
			{
				if(age>=21)
				{
					System.out.println("Credit card Approved");
				}
			}
		}
		else 
		{
			System.out.println("Credit card not approved");
		}*/
		
		//Employee Promotion
	  /*	Scanner in = new Scanner(System.in);
		System.out.println("Enter experience years:");
		int exp = in.nextInt();
		System.out.println("Enter Rating:");
		float rating = in.nextFloat();
		if(exp>=5)
		{
			if(rating>=4.5)
			{
				System.out.println("Eligible for Promotion");
			}
		}
		else
		{
			System.out.println("Not Eligible for Promotion");
		}*/
	//Scholarship Eligibility
	/*	Scanner in = new Scanner(System.in);
		System.out.println("Enter Marks:");
		int marks = in.nextInt();
		System.out.println("Enter Family Income:");
		long income = in.nextLong();
		if(marks>=90)
		{
			if(income<300000)
			{
				System.out.println("You are Eligible for Scholarship");
			}
		}
		else
		{
			System.out.println("Not Eligible for Scholarship");
		}*/
		
		//Income Tax
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Salary:");
		long salary =in.nextLong();
		if(salary<=250000)
		{
			System.out.println("No tax");
		}
		else if(salary<=500000)
		{
			System.out.println("5% tax");
		}
		else if(salary<=1000000)
		{
			System.out.println("20% of tax");
		}
		else 
		{
			System.out.println("30% tax");
		}*/
		
		//Employee Salary Hike
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Rating:");
		float rating = in.nextFloat();
		if(rating==5)
		{
			System.out.println("Hike is 20%");
		}
		else if(rating==4)
		{
			System.out.println("Hike is 15%");
		}
		else if(rating==3)
		{
			System.out.println("Hike is 10%");
		}
		else if(rating<3)
		{
			System.out.println("No Hike");
		}
		else 
		{
			System.out.println("Enter Valid Rating");
		}*/
		
		//Courier Charges
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Weight of courier:");
		float weight=in.nextFloat();
		if(weight<=1)
		{
			System.out.println("Courier charge is 50.Rs");
		}
		else if(weight<=5)
		{
			System.out.println("Courier charge is 100.Rs");
		}
		else if(weight<=10)
		{
			System.out.println("Courier charge is 150.Rs");
		}
		else {
			System.out.println("Courier charge is 200.Rs");
		}*/
		
		// Parking Fee
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter car parked in hours:");
		float hours= in.nextFloat();
		if(hours<=2)
		{
			System.out.println("Parking Fee is "+(hours*30)+".Rs");
		}
		else if(hours<=3)
		{
			System.out.println("Parking Fee is "+(hours*20)+".Rs");
		}
		else 
		{
			System.out.println("Parking Fee is "+(hours*10)+".Rs");
		}*/
		
		//Hotel Room Booking
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Room Type:");
		String s = in.next();
		System.out.println("Enter No.Of Days:");
		int days = in.nextInt();
		if(s=="Standard")
		{
			System.out.println("Bill is"+(days*200));
		}
		else if(s=="Delux")
		{
			System.out.println("Bill is"+(days*500));
		}
		else
		{
			System.out.println("Bill is"+(days*1000));
			
		}
			
		
		
	}

}

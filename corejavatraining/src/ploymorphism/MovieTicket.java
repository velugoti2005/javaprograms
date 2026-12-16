package ploymorphism;

public class MovieTicket {
	public void bookTicket(int tickets)
	{
		System.out.println(200*tickets);
	}
	public void bookTicket(int tickets,boolean isPremium)
	{
		if(isPremium)
		{
			System.out.println("tickets price is 350");
		}
		else
		{
			System.out.println("tickets price is 200");
		}
	}
	public void bookTicket(int tickets,boolean isPremium,double discount)
	{
		if(isPremium)
		{
			double total=tickets*350;
				double finalBill =total-((discount*total)/100);
					System.out.println(total);
		}
		else
		{
			double total=tickets*200;
			double finalBill=total-((discount*total)/100);
			System.out.println(total);
		}

	}

}

package interfaces;

public class UPI implements Payment{

	@Override
	public void pay(double amount) {
		System.out.println("Amount paid through UPI is"+amount);
		
	}
	

}

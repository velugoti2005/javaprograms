package interfaces;

public class CreditCard implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Amount paid through credit card is"+amount);
		
	}

}

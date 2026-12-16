package interfaces;

public class PayPal implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Amount paid through paypal is"+amount);
		
	}

}

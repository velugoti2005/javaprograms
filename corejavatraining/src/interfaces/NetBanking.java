package interfaces;

public class NetBanking implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Amount paid through net banking is"+amount);
		
	}

}

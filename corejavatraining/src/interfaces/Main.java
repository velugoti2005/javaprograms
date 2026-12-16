package interfaces;

public class Main {
	public static void main(String[] args) {
		Payment pay=new UPI();
		pay.pay(100);
	}
}
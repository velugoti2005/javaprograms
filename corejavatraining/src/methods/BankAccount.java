package methods;

public class BankAccount {
	double bal=1000;
	public double checkBalance()
	{
		System.out.print("Your Balance is:");
		return bal;
	}
	public void deposit(int amt)
	{
		bal=bal+amt;
		System.out.println("deposited successfully");
	}
	public double withdraw(int amt1)
	{
		bal=bal-amt1;
		return bal;
	}
	public void welcome()
	{
		System.out.println("Welcome to the Bank");
	}
	public static void main(String[] args) {
		BankAccount ba=new BankAccount();
		ba.welcome();
		System.out.println(ba.checkBalance());
		ba.deposit(200);
		System.out.println(ba.withdraw(50));
		
	}

}

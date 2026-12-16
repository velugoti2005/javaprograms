package encapsulation;

class Mobile{
	private String number1;
	private String name1;
	private int amount1;
	public void setNumber(String number) {
		if(number.length()==10)
		{
		this.number1 = number;
		}
		else
		{
			System.out.println("Number should contain 10 digits");
		}
	}
	public String getNumber() {
		return number1;
	}
	public void setName(String name) {
		this.name1 = name;
	}
	public String getName() {
		return name1;
	}
	public void setAmount(int amount) {
		if(amount>=10) {
		this.amount1 = amount;
		}
		else
		{
			System.out.println("Recharge amount should be more than 10");
		}
	}
	public int getAmount() {
		return amount1;
	}
	
}
class Recharge{
	public static void main(String[] args) {
		Mobile r = new Mobile();
		r.setName("Ram");
		System.out.println(r.getName());
		r.setAmount(1);
		System.out.println(r.getAmount());
		r.setNumber("967689369");
		System.out.println(r.getNumber());
	}
}

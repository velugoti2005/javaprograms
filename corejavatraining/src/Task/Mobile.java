package Task;

public class Mobile {
	int mobileId;
	String brand;
	String model;
	double price;
	public Mobile()
	{
		mobileId=1001;
		brand="Samsung";
		model="Galaxy A35";
		price=28000;
	}
	public Mobile(int mobileId,String brand,String model,double price)
	{
		this.mobileId=mobileId;
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	public Mobile(Mobile m1)
	{
		
		this.mobileId=m1.mobileId;
		this.brand=m1.brand;
		this.model=m1.model;
		this.price=m1.price;
	}
	void display()
	{
		System.out.println("MobileId:"+mobileId);
		System.out.println("Brand:"+brand);
		System.out.println("Model:"+model);
		System.out.println("Price:"+price);
	}
	public static void main(String[] args) {
		Mobile m= new Mobile();
		Mobile m1 = new Mobile(1002,"OnePlus","Nord CE5",24999);
		Mobile m2= new Mobile(m1);
		System.out.println("Mobile 1 details:");
		m.display();
		System.out.println("Mobile 2 details:");
		m1.display();
		m2.price=23000;
		System.out.println("Mobile 3 details:");
		m2.display();
		
	}

}

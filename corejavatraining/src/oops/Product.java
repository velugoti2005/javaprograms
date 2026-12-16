package oops;

public class Product {
	int pid;
	String name;
	double price;
	public Product()
	{
		this(102,"mobile",1000);
		System.out.println("Default Constructor");
		
	}
	public Product(int pid,String name,double price)
	{
		this(103,"charge");
		System.out.println("3 parameterized Constructor");
	}
	public Product(int pid,String name)
	{
		System.out.println("2 parameterized Constructor");
		
	}
	void display()
	{
		System.out.println(pid+" "+name+" "+price);
	}
	public static void main(String[] args) {
		Product p = new Product();
		//Product p = new Product(1323,"MAcBook",100000);
		//Product p1 = new Product(p);
		//p.display();
		//p1.display();
		
	}

}

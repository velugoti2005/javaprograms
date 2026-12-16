package oops;

public class Constructors1 {
//	int age;
//	String name;
//	public Constructors1()
//	{
//		System.out.println("Default Constructor");
//	}
//	//parameterized constructor
//	public Constructors1(int age,String name) {
//		this.age=age;
//		this.name=name;
//	}
//	Constructors1(Constructors1 s){
//		this.age=s.age;
//		this.name=s.name;
//		System.out.println("Hii");
//		
//	}
//	void display()
//	{
//		System.out.println("Age: "+age+" Name: "+name);	
//	}
	int eId;
	String eName;
	static String deptName="java";
	public Constructors1()
	{
	
	}
	public static void main(String[] args) {
		Constructors1 c = new Constructors1();
		Constructors1 c1= new Constructors1(20,"Nag");
		c1.display();
//		c1.display();
//		c2.display();
		
		
		
	}

}

package oops;

public class Employee {
	int eId;
	String eName;
	static String deptName;
	static {
		deptName="Java";
		System.out.println("Static block is executed");
	}
	{
		System.out.println("Instance block is executed");
		System.out.println("Employee registration started");
	}
	public static void main(String[] args) {
		Employee e = new Employee();
		e.eId=100;
		e.eName="Nag";
		System.out.println((e.eId)+" "+(e.eName)+" "+deptName);
		Employee e1 = new Employee();
		e1.eId=101;
		e1.eName="Tharun";
		System.out.println((e1.eId)+" "+(e1.eName)+" "+deptName);
		
		
	}

}

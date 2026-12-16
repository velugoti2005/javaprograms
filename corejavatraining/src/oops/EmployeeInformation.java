package oops;

public class EmployeeInformation {
	int empid;
	String empname;
	int salary;
	static String companyName;
	
    //static method
	static {
		companyName="ABC Technologies";
		System.out.println("Company Information Loaded");
	}
	
   //instance
	{
		System.out.println("Employee Object Created");
	}
	public static void main(String[] args) {
		EmployeeInformation emp1 = new EmployeeInformation();
		EmployeeInformation emp2 = new EmployeeInformation();
		EmployeeInformation emp3 = new EmployeeInformation();
		
		emp1.empid =1;
		emp1.empname = "Nag";
		emp1.salary = 80000;
		
		emp2.empid =2;
		emp2.empname = "Mahesh";
		emp2.salary = 70000;
		
		emp3.empid =3;
		emp3.empname = "Tharun";
		emp3.salary = 60000;
		
		System.out.println("\nEmployee 1 ");
		System.out.println("ID : " + emp1.empid);
		System.out.println("Name : " + emp1.empname);
		System.out.println("Salary : " + emp1.salary);
		
		System.out.println("\nEmployee 2 ");
		System.out.println("ID : " + emp2.empid);
		System.out.println("Name : " + emp2.empname);
		System.out.println("Salary : " + emp2.salary);
		
		System.out.println("\nEmployee 3 ");
		System.out.println("ID : " + emp3.empid);
		System.out.println("Name : " + emp3.empname);
		System.out.println("Salary : " + emp3.salary);
	}

}

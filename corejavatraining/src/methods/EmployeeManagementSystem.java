package methods;

public class EmployeeManagementSystem {
	int eId;
	String eName;
	double eSalary;
	static String company="Codegnan";
	public void displayEmployeeDetails(int eId,String eName,double eSalary)
	{
		System.out.println("Employee ID:"+eId);
		System.out.println("Employee Name:"+eName);
		System.out.println("Employee Salary:"+eSalary);
	}
	public double calculateAnnualSalary(double eSalary)
	{
		return eSalary*12;
	}
	public static void displayCompanyName()
	{
		System.out.println("Company name is:"+company);
	}
	public static void main(String[] args) {
		EmployeeManagementSystem em=new EmployeeManagementSystem();
		em.displayEmployeeDetails(101, "Nag", 50000);
		System.out.println("Annual Salary:"+ em.calculateAnnualSalary(50000));
		displayCompanyName();
		
	}

}

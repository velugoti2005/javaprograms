package Task;

public class Employee {
	int empId;
	String empName;
	String department;
	int salary;
	public Employee(int empid,String empname,String department1,int salary1)
	{
		empId=empid;
		empName=empname;
		department=department1;
		salary=salary1;
	}
	void display()
	{
		System.out.println(empId+" "+empName+" " +department+" "+salary);
	}
	public static void main(String[] args) {
		Employee e1=new Employee(101,"Ravi","HR",35000);
		Employee e2=new Employee(102,"Priya","Developer",55000);
		Employee e3=new Employee(103,"Krian","Testing",42000);
		e1.display();
		e2.display();
		e3.display();
	}

}

package objectsandclasses;

public class StudentDetails {
	int id;
	String name;
	String course;

	static {
		System.out.println("Student Management System Started");
	}
	{
		System.out.println("Student Object Created");
	}
	public void displayDetails()
	{
		System.out.println("Id:"+id);
		System.out.println("NAme:"+name);
		System.out.println("Course:"+course);
	}
	public static void main(String[] args) {
		StudentDetails s1=new StudentDetails();
		StudentDetails s2=new StudentDetails();
		s1.id=101;
		s1.name="Ravi";
		s1.course="Java";
		s2.id=102;
		s2.name="Priya";
		s2.course="Python";
		s1.displayDetails();
		s2.displayDetails();
	}

}

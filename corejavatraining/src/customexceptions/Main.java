package customexceptions;

 class Student {
		int studentId;
	 String	studentName;
		int marks1;
		int marks2;
	    int marks3;
	    public Student(	int studentId,String studentName,int marks1,int marks2,int marks3)
	    {
	    	this.studentId=studentId;
	    	this.studentName=studentName;
	    	this.marks1=marks1;
	    	this.marks2=marks2;
	    	this.marks3=marks3;
	    }
	    public void displayStudentDetails() {

	        System.out.println("Student ID: " + studentId);
	        System.out.println("Student Name: " + studentName);
	        System.out.println("Marks: " + marks1 + ", " + marks2 + ", " + marks3);
	        System.out.println();
	    }
	    public  void studentMarks() throws InvalidMarksException
	    {
	    	if(marks1<0||marks2<0||marks3<0||marks1>100||marks2>100||marks3>100)
	    	{
	    		throw new InvalidMarksException("Marks should be between 0 and 100!");
	    	}
	    	
	    }
	    public  int calctotalMarks()
	    {
			int total=marks1+marks2+marks3;
			return total;	
	    }
	    public  void calculatePercentage()
	    {
	    	int total=calctotalMarks();
	    	double percent=(total/300.0)*100;
	    	System.out.println("Percentage:"+percent);
	    }
	    public void checkResult() throws FailedException
	    {
	    	if(marks1<35||marks2<35||marks3<35)
	    	{
	    		throw new FailedException("Student failed in one or more subjects!");
	    	}
	    	System.out.println("Result:Student passed");
	    }
	    public void calctotalMarks(int total)
	    {
	    	System.out.println("Total Marks:"+total);
	    }

	}
	class InvalidMarksException extends Exception{
		public InvalidMarksException(String msg)
		{
			super(msg);
		}
	}
	class FailedException extends Exception{
		public FailedException(String msg)
		{
			super(msg);
		}
	}

public class Main{
	public static void main(String[] args) {
		Student s = new Student(101,"Rahul",80,75,90);
		try {
			s.displayStudentDetails();
			s.studentMarks();

            int total = s.calctotalMarks();

            s.calctotalMarks(total);

            s.calculatePercentage();

            s.checkResult();

        } catch (InvalidMarksException e) {

            System.out.println(e.getMessage());

        } catch (FailedException e) {

            System.out.println(e.getMessage());
        }
    }
}
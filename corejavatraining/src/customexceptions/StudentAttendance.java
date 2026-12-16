package customexceptions;

public class StudentAttendance {
	public static void studentAttendance(double attendance)
	{
		if(attendance<=75)
		{
		throw new InvalidAttendance("Attendance should be above 75%");
		}

	System.out.println("Your are eligible to write exam");
}
	public static void main(String[] args) {
		try {
			studentAttendance(10);
		}catch(InvalidAttendance ae)
		{
			System.out.println(ae.getMessage());
		}
		
		System.out.println("Program Finished");
	}

}
class InvalidAttendance extends RuntimeException{
	public InvalidAttendance(String msg)
	{
		super(msg);
	}
}
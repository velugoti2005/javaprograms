package Task;

public class Patient {
	int patient_ID;
	String patientName;
	String Disease;
	double Bill;
	public Patient()
	{
		this(101,"Rahul","Fever",2500);
		System.out.println("Patient Registration Started");
		
	}
	public Patient(int pid,String pname,String pdisease,double pbill)
	{
		
		patient_ID=pid;
		patientName=pname;
		Disease=pdisease;
		Bill=pbill;
	}
	void display()
	{
		System.out.println("Patient_ID:"+patient_ID);
		System.out.println("Patient Name:"+patientName);
		System.out.println("Disease:"+Disease);
		System.out.println("Bill Amount:"+Bill);
		
	}
	
	public static void main(String[] args) {
		Patient p = new Patient();
		p.display();
		
	}
	

}

package oops;
public class Student {
	int sid;
	String sname;
	float marks;
	public static void main(String[] args) {
		int a;
		Student s1 = new Student();
		Student s2=new Student();
		s1.sid=100;
		s1.sname="Nag";
		s1.marks=90.9f;
		//System.out.println(s1);
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		s1.sname="Nageswari";
		System.out.println(s1.sname);
		System.out.println(s2.sid);
	
		
	}

}

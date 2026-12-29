package collections;

public class Student implements Comparable<Student>{
	int sid;
	String name;
	public Student(int sid,String name)
	{
		this.sid=sid;
		this.name=name;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + "]";
	}
	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		//return Integer.compare(this.sid, s.sid);
		//return this.sid-s.sid;
		return this.name.compareTo(s.name);
	}
}

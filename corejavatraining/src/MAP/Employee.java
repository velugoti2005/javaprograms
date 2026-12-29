package MAP;

public class Employee implements Comparable<Employee> {
	private int id;
	private String name;
	private int did;
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Employee(int id, String name,int did) {
		super();
		this.id = id;
		this.name = name;
		this.did=did;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", did=" + did + "]";
	}
	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return this.id-o.id;
	}

}

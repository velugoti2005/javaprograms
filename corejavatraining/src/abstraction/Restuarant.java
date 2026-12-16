package abstraction;

public abstract class Restuarant {
	String name;
	String location;
	public Restuarant(String name,String location)
	{
		this.name = name;
		this.location =location;
	}
	
	public void display()
	{
		System.out.println(name);
		System.out.println(location);
	}
	public abstract void prepareFood();

}

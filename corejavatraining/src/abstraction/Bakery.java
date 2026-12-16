package abstraction;

public class Bakery extends Restuarant {

	public Bakery(String name, String location) {
		super(name, location);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void prepareFood() {
		System.out.println("Bakery items preparation started");
	}

}

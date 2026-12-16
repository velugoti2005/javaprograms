package abstraction;

public class PizzaRestaurant extends Restuarant {

	public PizzaRestaurant(String name, String location) {
		super(name, location);
		
	}



	@Override
	public void prepareFood() {
		// TODO Auto-generated method stub
		System.out.println("Pizza Preparation Started");
		
	}
	
	

}

package abstraction;

public class Main {
	public static void main(String[] args) {
		Restuarant res ;
		res= new PizzaRestaurant("Dominoo","kukatpally");
		res.display();
		res.prepareFood();
		res= new BiryaniRestaurant("Paradise","JNTU");
		res.display();
		res.prepareFood();
		res= new Bakery("CupCake","Kphb");
		res.display();
		res.prepareFood();
	}

}

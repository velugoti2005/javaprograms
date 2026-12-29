package thread;

class Restaurant{
	boolean foodReady=false;
	synchronized void waitingforFood()
	{
		System.out.println("Waiter:Customer placed an order");
		while(!foodReady)
		{
			try {
				System.out.println("Food is not Ready. Waiting.....");
				wait();
				 System.out.println(
		                    "Waiter: Received notification."
		                );
			}
			catch(InterruptedException ae)
			{
				Thread.currentThread().interrupt();
				return;
			}
			
		}
		System.out.println("Food is Ready");
		System.out.println("Waiter:Serving food to the customer");
	}
	synchronized void prepareFood()
	{
		System.out.println("Chef:Started Preapring food");
		try {
			Thread.sleep(2000);
		}catch(InterruptedException ae)
		{
			Thread.currentThread().interrupt();
			return;
		}
		foodReady=true;
		System.out.println("Food Preparation Completed");
		notify();
		System.out.println("Notify to the waiter");
	}
}
class Waiter extends Thread{
	Restaurant res;
	Waiter(Restaurant res)
	{
		this.res=res;
	}
	public void run()
	{
		res.waitingforFood();
	}
}
class Chef extends Thread {

    Restaurant restaurant;

    Chef(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void run() {
        restaurant.prepareFood();
    }
}


public class FoodOrder {
	public static void main(String[] args) {
		 Restaurant restaurant = new Restaurant();

	        Waiter waiter = new Waiter(restaurant);

	        Chef chef = new Chef(restaurant);

	        waiter.start();

	        chef.start();
	}

}

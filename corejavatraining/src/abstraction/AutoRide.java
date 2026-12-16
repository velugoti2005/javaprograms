package abstraction;

public class AutoRide extends Ride {

	public AutoRide(String driverName, String VehicleNumber, String Pickup, String Drop, double distance) {
		super(driverName, VehicleNumber, Pickup, Drop, distance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calcFare() {
		// TODO Auto-generated method stub
		return distance*10;
	}

}

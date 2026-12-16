package abstraction;

public class BikeRide extends Ride{

	public BikeRide(String driverName, String VehicleNumber, String Pickup, String Drop, double distance) {
		super(driverName, VehicleNumber, Pickup, Drop, distance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calcFare() {
		// TODO Auto-generated method stub
		return distance*5;
	}

}

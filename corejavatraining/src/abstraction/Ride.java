package abstraction;

public abstract class Ride {
	String driverName;
	String VehicleNumber;
	String Pickup;
	String Drop;
	double distance;
	public Ride(String driverName,String VehicleNumber,String Pickup,String Drop,double distance)
	{
		this.driverName=driverName;
		this.VehicleNumber=VehicleNumber;
		this.Pickup=Pickup;
		this.Drop=Drop;
		this.distance=distance;
	}
	public void displayDetails()
	{
		System.out.println("DriverName:"+driverName);
		System.out.println("Vehicle Number:"+VehicleNumber);
		System.out.println("Pickup:"+Pickup);
		System.out.println("Drop:"+Drop);
		System.out.println("Distance:"+distance);
	}
	public abstract double calcFare();
}

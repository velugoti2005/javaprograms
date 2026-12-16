package abstraction;

public class VehicleBooking {
	public static void main(String[] args) {
	Ride vb=new BikeRide("Raghu","2SBG223S","kukatpally","Jntu",10);
	vb.displayDetails();
	System.out.println("Price:"+vb.calcFare());
	Ride vb1=new CarRide("ravi","DJF484NF","Nijampet","ameerpet",10);
	vb1.displayDetails();
	System.out.println("Price:"+vb1.calcFare());
	Ride vb2=new AutoRide("rahul","2BFH423S","kPHB","GANDIPET",10);
	vb2.displayDetails();
	System.out.println("Price:"+vb2.calcFare());
	
    
	}
}

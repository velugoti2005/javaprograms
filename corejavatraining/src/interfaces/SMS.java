package interfaces;

public class SMS implements Notification{

	@Override
	public void sendNotification() {
		System.out.println("Notification is send through SMS");
		
	}

}

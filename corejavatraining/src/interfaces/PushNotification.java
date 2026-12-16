package interfaces;

public class PushNotification implements Notification {

	@Override
	public void sendNotification() {
		System.out.println("Notification sent through Push Notification");
	}

}

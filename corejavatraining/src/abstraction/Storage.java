package abstraction;

public abstract class Storage {
	String AccountName;
	double StorageCapacity;
	String  Mail;
	long PhoneNumber;
	public Storage(String AccountName,double StorageCapacity,String  Mail,long PhoneNumber)
	{
		this.AccountName=AccountName;
		this.StorageCapacity=StorageCapacity;
		this.Mail=Mail;
		this.PhoneNumber=PhoneNumber;
	}

}

package interfaces;

interface Storage {
	abstract  void storage();
}
class AWSS3 implements Storage{

	@Override
	public void storage() {
		System.out.println("File is uploaded in AWSS3");
	}
}
class GoogleCloudStorage implements Storage{

	@Override
	public void storage() {
		System.out.println("File uploaded in GoogleCloudStorage");
		
	}
}
class AzureBlobStorage implements Storage{

	@Override
	public void storage() {
		System.out.println("File uploaded in AzureBlobStorage");	
	}
}
public class Demo {
	public static void main(String[] args) {
		Storage s= new AWSS3();
		s.storage();
		Storage s1= new GoogleCloudStorage();
		s1.storage();
		Storage s3= new AzureBlobStorage();
		s3.storage();	
	}
}



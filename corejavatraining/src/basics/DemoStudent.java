package basics;
import java.util.*;
public class DemoStudent {
	public static void main(String[] args)
	{
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter StudentID:");
//		int StudentID=sc.nextInt();
//		sc.nextLine();
//		System.out.println("Enter StudentName:");
//		String StudentName=sc.nextLine();
//		System.out.println("Enter Age:");
//		int Age=sc.nextInt();
//		System.out.println("Enter Course name:");
//		String CourseName = sc.next();
//		System.out.println("Enter Course Fee:");
//		double fee=sc.nextDouble();
//		System.out.println("Enter City:");
//		String city=sc.next();
//		System.out.println(StudentID);
//		System.out.println(StudentName);
//		System.out.println(Age);
//		System.out.println(CourseName);
//		System.out.println(fee);
//		System.out.println(city);
		Scanner in = new Scanner(System.in);
		int productID=in.nextInt();
		String productName=in.next();
		float product_quantity=in.nextFloat();
		double product_discount=in.nextDouble();
		boolean product_available=in.nextBoolean();
		int product_price=in.nextInt();
		String product_code=in.next();
		char product_companycode=in.next().charAt(0);
		in.nextLine();
		String product_description=in.nextLine();
		System.out.println("ProductId id "+productID);
		System.out.println("Product name is "+productName);
		System.out.println("Product quantity is "+product_quantity);
		System.out.println("Product discount is "+product_discount);
		System.out.println("Prodduct availability "+product_available);
		System.out.println("Product Price is "+product_price);
		System.out.println("Product code is "+product_code);
		System.out.println("Product company code is "+product_companycode);
		System.out.println("Product Description is: "+product_description);
		
	}

}

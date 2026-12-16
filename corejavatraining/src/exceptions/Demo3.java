package exceptions;

public class Demo3 {
	public static void main(String[] args) {
		try {
			int a=78/3;
			try{
				System.out.println("Started");
				int age=89/0;
			}
			catch(ArithmeticException e)
			{
				System.out.println("dont enter denominator 0");
			}
			try {
				int dr[]=new int[7];
				dr[7]=78;
			}
			catch(ArrayIndexOutOfBoundsException e)
			{
				System.out.println("Array is out of bound");
			}
			finally {
				System.out.println("to close connections");
			}
		}catch(Exception e)
		{
			System.out.println("main execution");
		}
		System.out.println("normal execution");
	}

}

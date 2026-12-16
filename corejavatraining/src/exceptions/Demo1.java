package exceptions;

public class Demo1 {
	public static void main(String[] args) {
		try {
			int arr[]=new int[4];
			arr[3]=89;
			int val=90/10;
		}
		catch(ArithmeticException e)
		{
			System.out.println("dont enter denominator as zero");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("array is out of bound");
		}
		catch(Exception e)
		{
			System.out.println("error is:"+e.getMessage());
		}
		finally {
			System.out.println("to closed connections");
		}
		System.out.println("remaining 100 lines of code");
	}

}

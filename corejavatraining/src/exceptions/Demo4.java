package exceptions;

public class Demo4 {
	public static void main(String[] args) {
		try {
		int arr[]=new int[5];
		arr[4]=90/10;
		String s ="123";
		System.out.println(s.length());
		int val = Integer.parseInt(s);
		int index=s.charAt(2);
		String obj="hell";
		//Integer data=(Integer)obj;
		System.out.println("no errors:"+val+" "+index+" "+obj+" "+s);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("array is out od bound");
		}
		catch(NumberFormatException e)
		{
			System.out.println("cont convert string to number");
		}
		catch(NullPointerException e)
		{
			System.out.println("cant find length to null");
		}
		catch(ClassCastException e)
		{
			System.out.println("cant type cast of object");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Cant divide with zero");
		}
		catch(StringIndexOutOfBoundsException e)
		{
			System.out.println("String beyound execption ");
		}
		catch(Exception e)
		{
			System.out.println("main exception");
			System.out.println(e.getStackTrace());
		}
		finally {
			System.out.println("to close connections");
		}
		System.out.println("normal execution");
	}

}

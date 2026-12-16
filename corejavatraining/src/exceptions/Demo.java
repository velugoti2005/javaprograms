package exceptions;

import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int fnum=sc.nextInt();
		System.out.println("Enter second number:");
		int snum=sc.nextInt();
		try {
			int result=fnum/snum;
			System.out.println("result is:"+result);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Please enter denominator as zero....");
		}
		finally {
			System.out.println("always executed toi close connection");
		}
		System.out.println("Executed 100 lines of code");
	}

}

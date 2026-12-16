package exercise;
import java.util.Scanner;
public class Arithmetic {
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=in.nextInt();
		System.out.println("Enter num2:");
		int num2=in.nextInt();
		System.out.println("Enter operator:");
		String s=in.next();
		if(s.equals("+"))
		{
			System.out.println(num1+num2);
		}
		else if(s.equals("-"))
		{
			System.out.println(num1-num2);
		}
		else if(s.equals("/")) {
			
			if(num2!=0){
			System.out.println(num1/num2);
			}
			else
			{
				System.out.println("Error:Division by zero is not allowed");
			}
		}
		else if(s.equals("%"))
		{
			if(num2!=0)
			{
				System.out.println(num1%num2);
			}
			else
				
			{
				System.out.println("Error:Modulus with zero not allowed");
			}
		}
		else 
		{
			System.out.println(num1*num2);
		}
	}

}

package basics;
import java.util.Scanner;
public class ControlFLowIf {
	public static void main(String[] args)
	{
		/*Scanner in = new Scanner(System.in);
	    System.out.println("Enter Number:");
		int num=in.nextInt();
		if(num%2==0)
		{
			System.out.println("Even Number");
		}
		else
		{
			System.out.println("Odd Number");
		}
		in.close();*/
		/*Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		if(n==1)
		{
			System.out.println("Monday");
		}
		else if(n==2)
		{
			System.out.println("Tuesday");
		}
		else if(n==3)
		{
			System.out.println("Wednesday");
		}
		else if(n==4)
		{
			System.out.println("Thursday");
		}
		else if(n==5)
		{
			System.out.println("Friday");
		}
		else if(n==6)
		{
			System.out.println("Saturday");
		}
		else if(n==7)
		{
			System.out.println("Sunday");
		}
		else 
		{
			System.out.println("Invalid day");
		}*/
		Scanner in = new Scanner(System.in);
		System.out.println("Enter the Marks:");
		int marks=in.nextInt();
		if(marks<0 || marks>100)
		{
			System.out.println("Invalid marks");
		}
		else if(marks>=90 && marks <=100)
		{
			System.out.println('A');
		}
		else if(marks<=89 && marks>=75) 
		{
			System.out.println('B');
		}
		else if(marks<=74 && marks>=60)
		{
			System.out.println('C');
		}
		else if(marks<=59 && marks >=40)
		{
			System.out.println('D');
		}
		else
		{
			System.out.println("Fail");
		}
		in.close();
		
	}

}

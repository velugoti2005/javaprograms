package exercise;
import java.util.Scanner;
public class Divisible {
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = in.nextInt();
		if(n%5==0 && n%3==0)
		{
			System.out.println("Divisible by both 5 and 3");
		}
		else if(n%5==0)
		{
			System.out.println("Divisible by 5");
		}
		else if(n%3==0)
		{
			System.out.println("Divisible by 3");
		}
		else
		{
			System.out.println("Not divisible by both");
		}
		
	}

}

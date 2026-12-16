package exercise;
import java.util.Scanner;
public class Divisibility {
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n = in.nextInt();
		if(n%5==0)
		{
			System.out.println("Divisible by 5");
		}
		if(n%11==0)
		{
			System.out.println("Divisible by 11");
		}
		
	}

}

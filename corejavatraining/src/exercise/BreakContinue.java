package exercise;
import java.util.*;
public class BreakContinue {
	public static void main(String [] args)
	{
		//Scanner in = new Scanner(System.in);
		//System.out.println("Enter Number:");
		//int n = in.nextInt();
		
		/*for(int i=1;i<=n;i++)
		{
			if(i%5==0)
			{
				continue;
			}
			System.out.print(i+" ");
		}*/
		
		/*for(int i=1;i<=n;i++)
		{
			if(i==12)
			{
				break;
			}
			System.out.print(i+" ");
		}*/
		/*for(int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
				continue;
			}
			System.out.print(i+" ");
		}*/
		//Skip Negative Numbers
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter 10 numbers:");
		for(int i=1;i<=10;i++)
		{
			int num=in.nextInt();
			if(num<0)
			{
				continue;
			}
			else 
			{
				System.out.println(num);
			}
		}*/
		Scanner in =  new Scanner(System.in);
		int password = 9676;
		
		boolean b= false;
		for(int i=1;i<=5;i++)
		{
			int p=in.nextInt();
			if(p==password) {
				System.out.println(i+" ");
				break;
				
			}
		}
		
		
		
	}

}

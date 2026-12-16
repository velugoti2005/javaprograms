package exercise;
import java.util.*;
public class WhilePrgms {
	public static void main(String[] args)
	{
		//1.Reverse Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n= in.nextInt();
		// reverse number
		/*int rev=0;
		while(n>0)
		{
			int r= n%10;
			rev=rev*10+r;
			n=n/10;
			
		}
		System.out.println(rev);*/
		
		//2.count digits in number
		/*int count=0;
		while(n>0)
		{
			int rem= n%10;
			count++;
			n=n/10;
		}
		System.out.println(count);*/
		
		
		//3.print Numbers from 1 to 10
		/*int i=1;
	   while(i<=10)
	   {
		   System.out.print(i+" ");
		   i++;
	   }*/
		//4.Sum of N natural Numbers
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int sum=0;
		int i=1;
		while(i<=n)
		{
			sum=sum+i;
			i++;
		}
		System.out.println(sum);
				*/
		
		//5.sum of digits
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int sum=0;
		while(n>0)
		{
			int r = n%10;
			sum=sum+r;
			n=n/10;
		}
		System.out.println(sum);*/
		
		
		//6.even and odd from 1 to n
		
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int i=1;
		while(i<=n)
		{
			if(i%2==0) {
				System.out.println("Even");
			}
			else
			{
				System.out.println("Odd");
			}
			i++;
		}*/
		
		//7.Multiplication table
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int i=1;
		while(i<=10)
		{
			System.out.println(n+" x "+i+"="+(n*i));
			i++;
		}*/
		
		//8.Factorial Of Given Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int i=n;
		int fact =1;
		while(i>0)
		{
			fact=fact*i;
			i--;
		}
		System.out.println(fact);
		*/
		//9.Palindrome Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n= in.nextInt();
		int copy=n;
		int rev=0;
		while(n>0)
		{
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		if(copy==rev)
		{
			System.out.println("Palindrome Number");
		}
		else 
		{
			System.out.println("Not a Palindrome");
		}*/
		
		//10.Number is Prime Number or Not
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n =in.nextInt();
		int i=1;
		int count=0;
		while(i<=n)
		{
			if(n%i==0)
			{
				count++;
			}
			i++;
		}
		if(count==2)
		{
			System.out.println("Prime Number");
		}
		else 
		{
			System.out.println("Not a Prime Number");
		}*/
		
		//11.Fibonacci Series from 1 to n
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int a=0;
		int b=1;
		int i=1;
		while(i<=5)
		{
			System.out.print(a+" ");
			int s=a+b;
			a=b;
			b=s;
			i++;
		}*/
		//12.Perfect Number
				/*Scanner in = new Scanner(System.in);
				System.out.println("Enter Number:");
				int n = in.nextInt();
				int copy=n;
				int i=1;
				int sum=0;
				while(i<n)
				{
					if(n%i==0)
					{
						sum=sum+i;
					}
					i++;
				}
				if(copy==sum)
				{
					System.out.println("Perfect Number");
				}
				else
				{
					System.out.println("Not a Perfect Number");
				}*/
		//13.ArmStrong Number
				/*Scanner in = new Scanner(System.in);
				System.out.println("Enter Number:");
				int n = in.nextInt();
				int copy=n;
				int x=n;
				int sum=0;
				int count=0;
				while(n>0)
				{
					n=n/10;
					count++;
				}
				while(copy>0)
				{
					int r = copy%10;
					int i=1;
					int power=1;
					while(i<=count)
					{
						power=power*r;
						i++;
					}
					copy=copy/10;
					
					sum=sum+power;
				}
				if(x==sum)
				{
					System.out.println("Armstrong");
				}
				else 
				{
					System.out.println("Not an Armstrong");
				}
		*/
		//Prime Numbers from 1 to n
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		
		
		
		
		
	}
	

}

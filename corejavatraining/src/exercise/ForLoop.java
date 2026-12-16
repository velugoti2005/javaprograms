package exercise;
import java.util.*;
public class ForLoop {
	public static void main(String[] args)
	{
		//1.Even Odd
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number");
		int n = in.nextInt();
		for(int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
				System.out.printf("%d is Even",i);
				System.out.println();
			}
			else 
			{
				System.out.printf("%d is Odd",i);
				System.out.println();
			}*/
		/*System.out.println("********* Even Numbers ***************");
		for(int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
				System.out.print(i+" ");
			}
		}
		System.out.println();
		System.out.println("********* Odd Numbers *********");
		for(int i=1;i<=n;i++)
		{
			if(i%2!=0)
			{
				System.out.print(i+" ");
			}
		}*/
		
		
		//2.Multiplication Table
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		for(int i=1;i<=10;i++)
		{
			System.out.println(n+"x"+ i +"=" +(n*i));
		}*/
		
		//3.Sum of N natural Numbers
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Range:");
		int n = in.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++)
		{
			sum=sum+i;
		}
		System.out.println("Sum of N natural numbers are "+sum);
		in.close();*/
		
		//4.Factorial Of Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int fact=1;
		for(int i=n;i>=1;i--)
		{
			fact = fact *i;
		}
		System.out.println("Factorial of given Number is:"+fact);*/
		
		//5.Reverse Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int r=0;
		for(int i=n;n>0;n=n/10)
		{
			int rem=n%10;
			r=r*10+rem;
			
		}
		System.out.println(r);*/
		//6.Palindrome
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int r=0;
		int temp=n;
		for(;n>0;n=n/10)
		{
			int rem=n%10;
			r=r*10+rem;
			
		}
		if(r==temp
		{
			System.out.println("Palindrome Number");
		}
		else
		{
			System.out.println("Not a Palindrome");
		}*/
		//7.count of digits in number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter The number:");
		int n = in.nextInt();
		int count=0;
		for(;n>0;n=n/10)
		{
			count++;
		}
		System.out.println(count);
		*/
		
		//8.Sum of digits in number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int sum=0;
		for(;n>0;n=n/10)
		{
			int r=n%10;
			sum=sum+r;
			
		}
		System.out.println(sum);
		*/
		//9.Prime Numbers
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Prime Number");
		}
		else
		{
			System.out.println("Not a Prime Number");
		}*/
		
		//10.PRIME NUMBER FROM 1 TO N
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		for(int i=2;i<=n;i++)
		{
			int count=0;
			for(int j=1;j<=i;j++)
			{
				if(i%j==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println(i);
			}
		}*/
		//11.Armstrong
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = in.nextInt();
		double sum=0;
		int count=0;
		int copy=n;
		int l=n;
		for(;n>0;n=n/10)
		{
			int r= n%10;
			count++;
			
		}
		for(;l>0;l=l/10)
		{
			int r=l%10;
			double x=Math.pow(r, count);
			sum=sum+x;
			
		}
	
		if(copy==sum)
		{
			System.out.println("Armstrong Number");
		}
		else
		{
			System.out.println("Not an Armstrong Number");
		}*/
		
		///12.Fibonacci Series
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Number:");
		int n = in.nextInt();
		int a=0;
		int b=1;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a+" ");
			int sum=a+b;
			a=b;
			b=sum;
		}
		//13.Perfect Number
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		int sum=0;
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
				
			{
				sum=sum+i;
			}
		}
		if(sum==n)
		{
			System.out.println("Perfect Number");
		}
		else
		{
			System.out.println("Not a perfect Number");
		}*/
		
		
		
		
		
			
		
		
		
		
		
		
	}

}

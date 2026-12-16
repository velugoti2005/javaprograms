package exercise;
import java.util.*;
public class DoWhile {
	public static void main(String[] args) {
		/*int i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 10);
        */
		Scanner in = new Scanner(System.in);
		//int n= in.nextInt();
		//int i=1;
		/*int sum=0;
		do {
			sum=sum+i;
			i++;
		}
		while(i<=n);
		System.out.println(sum);*/
		/*int fact=1;
		do {
			fact=fact*n;
			n--;
		}
		while(n>0);
		System.out.println(fact);*/
		/*do {
			if(i%2==0)
			{
				System.out.println("Even");
			}
			else 
			{
				System.out.println("Odd");
			}
			i++;
			
		}while(i<=n);	
		*/
		/*do {
			System.out.println(n+"X"+i+"="+(n*i));
			i++;
		}
		while(i<=10);
		*/
		/*int count=0;
		do {
			n=n/10;
			count++;
		}
		while(n>0);
		System.out.println(count);*/
		
		//Sum of Digits
		/*int sum=0;
		do {
			int rem=n%10;
			sum=sum+rem;
			n=n/10;
		}
		while(n>0);
		System.out.println(sum);
		*/
		// Reverse Number
		/*int rev=0;
		do {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}while(n>0);
		System.out.println(rev);
		*/
		//Check whether prime 
		/*int count=0;
		do {
			if(n%i==0)
			{
				count++;
			}
			i++;
		}while(i<=n);
		if(count==2)
		{
			System.out.println("Prime Number");
		}
		else
		{
			System.out.println("Not a Prime Number");
		}*/
		//Palindrome Number
		/*int copy=n;
		int rev=0;
		do {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}while(n>0);
		if(copy==rev)
		{
			System.out.println("Palindrome Number");
		}
		else
		{
			System.out.println("Not a Palindrome Number");
		}*/
		//Armstrong Number
		/*int copy=n;
		int x=n;
		int count=0;
		int sum=0;
		do {
			count++;
			n=n/10;
		}while(n>0);
		
	do {
		int power=1;
		int i=1;
		int rem=x%10;
		do {
			power=power*rem;
			i++;
			
		}while(i<=count);
		sum=sum+power;
		x=x/10;
		
	}while(x>0);
	if(sum==copy)
	{
		System.out.println("Armstrong Number");
	}
	else
	{
		System.out.println("Not an Armstrong Number");
	}*/
		//Fibonacci Numbers
		/*int a=0;
		int b=1;
		int i=1;
		do {
			System.out.print(a+" ");
			int c=a+b;
			a=b;
			b=c;
			i++;
		}
		while(i<=n);*/
		//Greatest Of Three
		/*int a = in.nextInt();
		int b=in.nextInt();
		int c = in.nextInt();
		int max=a;
		int i=1;
		do {
			if(i==1)
			{
				if(b>max)
				{
					max=b;
				}
			}
			else
			{
				if(c>max)
				{
					max=c;
				}
			}
			i++;
			
		}
		while(i<=2);
		System.out.println(max);*/
		//Perfect Number
		/*int n=in.nextInt();
		int i=1;
		int sum=0;
		do {
			if(n%i==0)
			{
				sum=sum+i;
			}
			i++;
		}while(i<n);
		if(sum==n)
		{
			System.out.println("perfect Number");
		}
		else
		{
			System.out.println("Not a Perfect Number");
		}*/
		//Print primes from 1 to 100
		/*int n = in.nextInt();
		int i=1;
		do {
			int count=0;
			int j=1;
			do {
				if(i%j==0)
				{
					count++;
				}
				j++;
			}while(j<=i);
			if(count==2)
			{
				System.out.print(i+" ");
			}
			i++;
			
		}while(i<=n);*/
	
	}

}

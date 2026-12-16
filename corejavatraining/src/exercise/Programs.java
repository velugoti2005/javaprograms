package exercise;
import java.util.Scanner;
public class Programs {
	public static void main(String[] args)
	{
		//check whether a number is positive or negative
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		if(n<0)
		{
			System.out.println("Negative Number");
		}
		else 
		{
			System.out.println("Positive Number");
		}
		*/
		
		//check even or odd
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n = in.nextInt();
		if(n%2==0)
		{
			System.out.println("Even Number");
		}
		else
		{
			System.out.println("Odd Number");
		}*/
		
		//check largest of two
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=in.nextInt();
		System.out.println("Enter num2:");
		int num2=in.nextInt();
		if(num1>num2)
		{
			System.out.printf("%d is greater",num1);
		}
		else if(num1==num2)
		{
			System.out.printf("Both are Equal");
		}
		else 
		{
			System.out.printf("%d is greater",num2);
		}*/
		
		//greatest of three numbers
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=in.nextInt();
		System.out.println("Enter num2:");
		int num2=in.nextInt();
		System.out.println("Enter num3:");
		int num3=in.nextInt();
		if(num1>num2 && num1>num3)
		{
			System.out.printf("%d is largest",num1);
		}
		else if(num2>num1 && num2>num3)
		{
			System.out.printf("%d is largest",num2);
		}
		else
		{
			System.out.printf("%d is largest",num3);
		}*/
		
		//Eligible to Vote
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = in.nextInt();
		if(age>=18)
		{
			System.out.println("Eligible to vote");
		}
		else 
		{
			System.out.println("Not Eligible to Vote");
		}
		*/
		
		//Leap Year
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Year:");
		int year = in.nextInt();
		if(year%4==0 || year%400==0 && year%100!=0)
		{
			System.out.println("Leap Year");
		}
		else
		{
			System.out.println("Not a Leap Year");
		}*/
		
		//Divisible by 5 and 11
		/*Scanner in = new Scanner(System.in);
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
		*/
		
		//Vowel or Consonant
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter the character:");
		char ch = in.next().charAt(0);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		{
			System.out.println("Character is Vowel");
		}
		else 
		{
			System.out.println("Character is Consonant");
		}*/
		
		//UpperCase and LowerCase
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Name:");
		String name = in.next();
		System.out.println(name.toLowerCase());
		System.out.println(name.toUpperCase());
		*/
		
		//Zero ,positive,negative
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number:");
		int n = in.nextInt();
		if(n<0)
		{
			System.out.println("Negative Number");
		}
		else if(n>0) 
		{
			System.out.println("Positive Number");
		}
		else
		{
			System.out.println("Zero");
		}*/
		
		// Smallest of Three
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=in.nextInt();
		System.out.println("Enter num2:");
		int num2=in.nextInt();
		System.out.println("Enter num3:");
		int num3=in.nextInt();
		if(num1<num2 &&num1<num3)
		{
			System.out.println("num1 is smaller");
		}
		else if(num2<num1 && num2<num3)
		{
			System.out.println("num2 is smaller");
		}
		else
		{
			System.out.println("num3 is smaller");
		}*/
		
		//Student pass or fail
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Marks:");
		int marks = in.nextInt();
		if(marks>=35)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}*/
		
		//Grades
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter marks:");
		int marks = in.nextInt();
		if(marks>90)
		{
			System.out.println("A");
		}
		else if(marks>80)
		{
			System.out.println("B");
		}
		else if(marks>70)
		{
			System.out.println("C");
		}
		else if(marks>60)
		{
			System.out.println("D");
		}
		else 
		{
			System.out.println("Fail");
		}*/
		
		//Equilateral Triangle
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter side1:");
		int s1=in.nextInt();
		System.out.println("Enter side2:");
		int s2=in.nextInt();
		System.out.println("Enter side3:");
		int s3=in.nextInt();
		if(s1==s2 && s2==s3 && s1==s3)
		{
			System.out.println("Equilateral Triangle");
		}
		else
		{
			System.out.println("Not an Equilateral Triangle");
		}*/
		
		//Valid triangle
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter side1:");
		int s1=in.nextInt();
		System.out.println("Enter side2:");
		int s2=in.nextInt();
		System.out.println("Enter side3:");
		int s3=in.nextInt();
		if(s1+s2+s3==180)
		{
			System.out.println("Valid Triangle");
		}
		else
		{
			System.out.println("Not valid Triangle");
		}
		*/
		
		// Electricity bill
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter number of units consumed:");
		int n = in.nextInt();
		if(n<0)
		{
			System.out.println("Invalid Input:Units cannot be negative");
		}
		else if(n>0 &&n<=100)
		{
			System.out.println(n*2);
		}
		else if(n>100 && n<=200)
		{
			System.out.println(n*3);
		}
		else
		{
			System.out.println(n*5);
		}*/
		
		//Employee bonus
		Scanner in = new Scanner(System.in);
		System.out.println("Enter your Experience:");
		int experience=in.nextInt();
		if(experience<0)
		{
			System.out.println("No Bonus amount");
		}
		else if(experience<5)
		{
			System.out.println("Bonus amount is 1000");
		}
		else if(experience<10)
		{
			System.out.println("Bonus amount is 5000");
		}
		else
		{
			System.out.println("Bonus amount is 10000");
		}
		
		
		
		
	}

}

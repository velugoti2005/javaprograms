package methods;
import java.util.*;
public class StudentManagement {
	Scanner in = new Scanner(System.in);
	int n = in.nextInt();
	int arr[]=new int [n];
	public void acceptMarks()
	{
		for(int i=0;i<n;i++)
		{
			arr[i]=in.nextInt();
		}
	}
	public int totalSum()
	{
		int total=0;
		for(int i=0;i<n;i++)
		{
			total=total+arr[i];
		}
		return total;
	}
	public double totalAvg(int total)
	{
		double avg=total/n;
		return avg;
	}
	public String FindGrade(double avg)
	{
		String ch;
		if(avg>=90)
		{
			ch="A+";
		}
		else if(avg>=80)
		{
			ch="A";

		}
		else if(avg>=70)
		{
			ch="B";
		}
		else if(avg>=60)
		{
			ch="C";
		}
		else
		{
			ch="Fail";
		}
		return ch;
	}
	void display(int total,double avg,String ch)
	{
		System.out.println("Total Marks:"+total);
		System.out.println("Average:"+avg);
		System.out.println("Grade:"+ch);
	}
	public static void main(String[] args) {
		StudentManagement sm=new StudentManagement ();
		sm.acceptMarks();
		int total=sm.totalSum();
		double avg1=sm.totalAvg(total);
		String grade=sm.FindGrade(avg1);
		sm.display(total, avg1, grade);
		
	}

}

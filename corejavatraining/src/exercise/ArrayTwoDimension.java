package exercise;
import java.util.*;
public class ArrayTwoDimension {
	public static void main(String[] args) {
		/*Scanner in = new Scanner(System.in);
		int m=in.nextInt();
		int n = in.nextInt();
		int[][] arr=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				arr[i][j]=in.nextInt();
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}*/
		/*int[][] arr = {{80,75},{85,90},{70,80},{30,40}};
		for(int i=0;i<arr.length;i++)
		{
			int sum=0;
			for(int j=0;j<arr[i].length;j++)
			{
				sum=sum+arr[i][j];
				//System.out.print(arr[i][j]+" ");
			}
			System.out.println("Student "+(i+1)+" total marks "+sum);
		}
		
		/*for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}*/
		/*int [][] tickets= {{1,0,1,1},{1,1,0,1},{0,1,1,1}};
		for(int i=0;i<tickets.length;i++)
		{
			for(int j=0;j<tickets[i].length;j++)
			{
				if(tickets[i][j]==1) {
					System.out.print("Booked"+" ");
					}
				else
				{
					System.out.print("Available"+" ");
				}
			}
			System.out.println();
		}*/
//		int[][] arr = {{10, 15, 20},
//			    {25, 30, 35},
//			    {40, 45, 50}
//			};

		/*for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
	        {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}*/
		/*int even=0;
		int odd=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]%2==0)
				{
					even++;
				}
				else
				{
					odd++;
				}
			}
		}
		System.out.println("Even Count:"+even);
		System.out.println("Odd Count:"+odd);
		*/
		/*int[][] arr = {{10, 25, 30},{45, 20, 15},{12, 80, 35}};
		for(int i=0;i<arr.length;i++)
		{
			int largest=0;
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]>largest)
				{
					largest=arr[i][j];
				}
			}
			System.out.println("Row "+(i+1)+" element is "+largest);
		}*/
		/*int[][] arr = {{10, 20, 30},{40, 50, 60},{70, 80, 90}};
		for(int j=0;j<arr[0].length;j++)
		{
			int sum=0;
			for(int i=0;i<arr.length;i++)
			{
				sum=sum+arr[i][j];
			}
			System.out.println("Sum of "+(j+1)+" column is "+sum);
		}*/
		/*int[][] arr = {{10, 20, 30},{40, 50, 60},{70, 80, 90}};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i][i];
		}
		System.out.println("Sum of Diagonal elements is "+sum);*/
		int[][] arr = {
			    {1, 2, 3},
			    {10,20,30}
			};
			for(int i=0;i<arr[0].length;i++)
			{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[j][i]+" ");
			}
			System.out.println();
		}
		
	}

}

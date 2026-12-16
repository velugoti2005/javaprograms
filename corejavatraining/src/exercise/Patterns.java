package exercise;
import java.util.*;
public class Patterns {
	public static void main(String[] args)
	{
		
		/*for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.print("*-");
			}
			System.out.println();
		}*/
		
		/*for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.print("*");
				if(j!=5)
				{
					System.out.print("-");
				}
			}
			System.out.println();
		}*/
		/*int  n=3;
		int x=20;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=x;j++)
			{
				System.out.print("*");
				if(j!=x)
				{
					System.out.print("-");
				}
			}
			System.out.println();
		}*/
		/*int n=10;
		int x=3;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=x;j++)
			{
				System.out.print("*");
				if(j!=x)
				{
					System.out.print("-");
				}
			}
			System.out.println();
		}*/
		/*int n=5;
		int x=5;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=x;j++)
			{
				if(i==1||i==n||j==1||j==n)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}System.out.println();
		}
		*/
		/*int n=4;
		int x=30;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=x;j++)
			{
				if(i==1||i==n||j==1||j==x)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}System.out.println();
		}*/
		/*int r=6;
		int c=5;
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c-i;j++)
			{
				System.out.print(" ");
			}
			for(int k=0;k<c;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}*/
//      int n =5;
//		//Rows
//		for(int i=1;i<=n;i++)
//		{
//			//Columns
//			for(int j=1;j<=n;j++)
//			{
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//		for(int i=4;i>=1;i--)
//		{
//			for(int j=1;j<=n;j++)
//			{
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//         for(char i='D';i>='A';i--)
//  		{
//        	 for(char  j='D';j>='A';j--)
//  			{
//  				System.out.print(j+" ");
//  			}
//  			System.out.println();
//  		}
//      for(int i=1;i<=n;i++)
//      {
//    	  for(int j=1;j<=n;j++)
//    	  {
//    		  if(i==j||i+j==(n+1))
//    		  {
//    		  System.out.print("* ");
//    		  }
//    		  else
//    		  {
//    			  System.out.print("- ");
//    		  }
//    	  }
//    	  System.out.println();
//      }
//      for(int i=1;i<=n;i++)
//      {
//    	  for(int j=1;j<=n;j++)
//    	  {
//    		  if(i==j)
//    		  {
//    		  System.out.print("* ");
//    		  }
//    		  else
//    		  {
//    			  System.out.print("- ");
//    		  }
//    	  }
//    	  System.out.println();
//      }
		//right angle triangle
		int n =5;
//		for(int i=1;i<=n;i++)
//		{
//			for(int j=1;j<=i;j++)
//			{
//				System.out.print("*"+" ");
//			}
//			System.out.println();
//		}
//		for(int i=1;i<=n;i++)
//			{
//				for(int j=1;j<=i;j++)
//				{
//					System.out.print(j+" ");
//				}
//				System.out.println();
//			}
//		for(int i=1;i<=n;i++)
//			{
//				for(int j=1;j<=i;j++)
//				{
//					System.out.print(i+" ");
//				}
//				System.out.println();
//			}
//		for(int i=n;i>=1;i--)
//			{
//				for(int j=1;j<=i;j++)
//				{
//					System.out.print(i+" ");
//				}
//				System.out.println();
//			}
//		for(int i=n;i>=1;i--)
//		{
//			for(int j=1;j<=i;j++)
//			{
//				System.out.print(j+" ");
//			}
//			System.out.println();
//		}
//		for(int i=1;i<=n;i++)
//		{
//			for(int j=2;j<=i;j++)
//			{
//				System.out.print(" ");
//			}
//			for(int k=n;k>=i;k--)
//			{
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n-i;j++)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
//		
		}

}

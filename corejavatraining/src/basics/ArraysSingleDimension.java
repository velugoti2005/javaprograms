package basics;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysSingleDimension {
	public static void main(String[] args)
	{
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Size:");
		int n=in.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter elements:");
		for(int i=0;i<n;i++)
		{
			arr[i]=in.nextInt();
			System.out.print(arr[i]+" ");	
		}*/
		/*int arr[]= {10,20,30,40,50};
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}*/
		/*int arr[]= {10,20,30,40,50};
		for(int a:arr)
		{
			System.out.print(a+" ");
		}*/
		//Array Elements in reverse order
		/*int arr[]= {10,20,30,40,50};
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}*/
		//Sum of array elements
		/*int arr[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("Sum is "+sum);
		*/
		//Largest in array
//		Scanner in = new Scanner(System.in);
//		int n =in.nextInt();
//		int arr[]=new int[n];
		/*int max=0;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=in.nextInt();
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.println(max);*/
		/*int arr[]= {10,30,8,7,90};
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println(min);*/
		
//		Scanner in = new Scanner(System.in);
//		System.out.println("Enter Size:");
//		int n=in.nextInt();
//		int arr[]=new int[n];
//		System.out.println("Enter elements:");
//		int min=Integer.MAX_VALUE;
//		for(int i=0;i<n;i++)
//		{
//			arr[i]=in.nextInt();
//			if(arr[i]<=min)
//			{
//				min=arr[i];
//			}
//		}
//		System.out.println(min);
//		Scanner in = new Scanner(System.in);
//    	System.out.println("Enter Size:");
//		int n=in.nextInt();
//        int arr[]=new int[n];
//        for(int i=0;i<arr.length;i++)
//        {
//        	arr[i]=in.nextInt();
//        }
        /*for(int i=0;i<arr.length;i++)
        {
        	if(arr[i]%2==0)
        	{
        		System.out.println(arr[i]+" is Even");
        	}
        	else 
        	{
        		System.out.println(arr[i]+" is Odd");
        	}
        }*/
        /*for(int i=0;i<arr.length;i++)
        {
        	for(int j=i+1;j<arr.length;j++)
        	{
        		if(arr[i]==arr[j]) {
        			System.out.print(arr[i]+" ");
        		}
        	}
        }*/
        //Prime Numbers in arr
        /*for(int i=0;i<arr.length;i++)
        {
        	int count=0;
        	for(int j=1;j<=arr[i];j++)
        	{
        		if(arr[i]%j==0)
        		{
        			count++;
        		}
        	}
        	if(count==2)
        	{
        		System.out.print(arr[i]+" ");
        	}
        }*/
//        boolean flag;
//        for(int i=0;i<arr.length;i++)
//        {
//        flag =true;	
//        	for(int j=0;j<arr.length;j++)
//        	{
//        		if(i != j && arr[i]==arr[j]) {
//        			flag = false;
//        			//break;	
//        		}
//        	}
//        if(flag == true) {
//        	System.out.print(arr[i] + " ");
//        }
        //Arrays.sort(arr);
//        int largest=arr[0];
//        int secondlargest=0;
//        for(int i=1;i<arr.length;i++) {
//        	if(arr[i]>largest)
//        	{
//        		secondlargest=largest;
//        		largest=arr[i];
//        	}
//        	else if(arr[i]<largest && arr[i]>secondlargest)
//        	{
//        		secondlargest=arr[i];
//        	}
//        }
//        System.out.println(secondlargest);
//        int min=arr[0];
//        int smin=arr[1];
//        for(int i=1;i<arr.length;i++)
//        {
//        	if(arr[i]<min)
//        	{
//        		smin=min;
//        		min=arr[i];
//        	}
//        	else if(arr[i]>min && arr[i]<smin)
//        	{
//        		smin=arr[i];
//        	}
//        }
//        System.out.println(smin);
      //Move all zeroes at end
//		int arr[]= {3,5,0,2,3,0};
//		int j=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]!=0)
//			{
//				arr[j]=arr[i];
//				j++;
//			}
//		}
//		while(j<arr.length) {
//			arr[j]=0;
//			j++;
//		}
//		System.out.println(Arrays.toString(arr));
//		int arr[]= {3,5,0,2,3,0};
//		int j=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]==0)
//			{
//				int temp=arr[i];
//				arr[i]=arr[j];
//				arr[j]=temp;
//				j++;
//			}
//		}
//		System.out.println(Arrays.toString(arr));
		
	}

}

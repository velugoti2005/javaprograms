package functionrecursion;

public class Factorial {
//	public static int fact(int n,int fact)
//	{
//		if(n<=0) {
//			return fact;
//		}
//		fact=fact*n;
//		return fact(n-1,fact);
//	}
//	public static void main(String[] args) {
//		int res =fact(5,1);
//		System.out.println(res);
//	}
	public static int factorial(int n)
	{
		if(n==1)
		{
			return 1;
		}
		return n*factorial(n-1);
	}
	public static void main(String[] args) {
		System.out.println(factorial(5));
	}

}

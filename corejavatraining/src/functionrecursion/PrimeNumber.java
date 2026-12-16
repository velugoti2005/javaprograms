package functionrecursion;

public class PrimeNumber {

	public static boolean prime(int n,int i)
	{
		if(n<=1)
		{
			return false;
		}
		if(i==n)
		{
			return true;
		}
		if(n%i==0)
		{
			return false;
		}
		return prime(n,i+1);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		if(prime(5,2))
		{
			System.out.println("Prime");
		}
		else
		{
			System.out.println("Not prime");
		}

	}

}

package functionrecursion;

public class SumOfDigits {
	public static int SumOfDigits(int n,int r)
	{
		if(n<=0)
		{
			return r;
		}


		return SumOfDigits(n/10,r*10+n%10);
	}
	public static void main(String[] args) {
		System.out.println(SumOfDigits(123,0));
		
	
	}

}

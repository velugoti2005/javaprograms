package functionrecursion;

public class SumOfNatual {
	public static int addNum(int i,int n,int sum)
	{
		if(i>n)
		{
			return sum;
		}
		sum=sum+i;
		return addNum(i+1,n,sum);
		
	}
	public static void main(String[] args) {
		System.out.println(addNum(1,10,0));
		
	}

}

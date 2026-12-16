package basics;
import java.util.Scanner;
public class ForDemo {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = in.nextInt();
        for(int i=1;i<=10;i++)
        {
        	int mul =n*i;
        	System.out.println(n+" X "+i+" = "+mul);
        }
        System.out.println();
        System.out.println("*************Reverse Order************");
        // ********* Reverse Order**********
        for(int i=10;i>=1;i--)
        {
        	System.out.println(n+" x "+i+" = "+(n*i));
        }
	}

}

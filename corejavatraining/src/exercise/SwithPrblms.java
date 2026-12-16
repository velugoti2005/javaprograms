package exercise;
import java.util.Scanner;
public class SwithPrblms {
	public static void main(String[] args)
	{
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter num1:");
		int num1=in.nextInt();
		System.out.println("Enter num2");
		int num2=in.nextInt();
		System.out.println("Enter Operator:");
		String operator=in.next();
		switch(operator)
		{
		case "+":
			System.out.println(num1+num2);
			break;
		case "-":
			System.out.println(num1-num2);
			break;
		case "*":
			System.out.println(num1*num2);
			break;
		case "/":
			System.out.println(num1/num2);
			break;
		case "%":
			System.out.println(num1%num2);
			break;
		default:
			System.out.println("Invalid Operator");
		}*/
		
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Option:");
		int option = in.nextInt();
		switch(option)
		{
		case 1:
			System.out.println("Credit");
			break;
		case 2:
			System.out.println("Withdraw");
			break;
		case 3:
			System.out.println("Check Balance");
			break;
		case 4:
			System.out.println("Change Pin");
			break;
		case 5:
			System.out.println("Change Mobile Number");
			break;
		default:
			System.out.println("Invalid Option");
		}*/
		
		/*Scanner in = new Scanner(System.in);
		System.out.println("Enter Character:");
		char ch=in.next().charAt(0);
		switch(ch) {
		case 'A':
			System.out.println("Vowel");
			break;
		case 'E':
			System.out.println("Vowel");
			break;
		case 'I':
			System.out.println("Vowel");
			break;
		case 'O':
			System.out.println("Vowel");
			break;
		case 'U':
			System.out.println("Vowel");
			break;
		case 'a':
			System.out.println("Vowel");
			break;
		case 'e':
			System.out.println("Vowel");
			break;
		case 'i':
			System.out.println("Vowel");
			break;
		case 'o':
			System.out.println("Vowel");
			break;
		case 'u':
			System.out.println("Vowel");
			break;
			
			default:
			System.out.println("Consonants");
			*/
		Scanner in = new Scanner(System.in);
		System.out.println("Enter Character:");
		char ch=in.next().charAt(0);
		switch(ch)
		{
		case 'a','e','i','o','u','A','E','I','O','U':
			System.out.println("Vowels");
			break;
		case 'b','c','d','f','g','h','j','k','l','m','n','p','q','r','s','t','v','w','x','y','z','B','C','D','F','G','H','J','K','L','M','N','P','Q','R','S','T','V','W','X','Y','Z':
			System.out.println("Consonant");
		    break;
		default:
			System.out.println("Invalid Character");
		
			
		}
	}

}

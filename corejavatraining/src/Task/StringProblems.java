package Task;

public class StringProblems {
	public static void main(String[] args) {
		
		//1. Count Characters in a String
//         String s="Hello";
//         System.out.println(s.length());
		//2. Count Vowels and Consonants
//		String s="education";
//		int vow=0;
//		int con=0;
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'||s.charAt(i)=='A'||s.charAt(i)=='E'||s.charAt(i)=='I'||s.charAt(i)=='O'||s.charAt(i)=='U')
//			{
//				vow++;
//			}
//			else
//			{
//				con++;
//			}
//		}
//		System.out.println("Vowels:"+vow);
//		System.out.println("Consonants:"+con);
		//3. Convert String to Uppercase and Lowercase
//		String s ="Java Programming";
//		System.out.println(s.toLowerCase());
//		System.out.println(s.toUpperCase());
		//4. Reverse a String
//		String s = "Hello";
//		String r="";
//		for(int i=s.length()-1;i>=0;i--)
//		{
//			r=r+s.charAt(i);
//		}
//		System.out.println(r);
		//5. Check Whether a String is Palindrome
//		String s="madam";
//		String r="";
//		for(int i=s.length()-1;i>=0;i--)
//		{
//			r=r+s.charAt(i);
//		}
//		if(r.equals(s))
//		{
//			System.out.println("Palindrome");
//		}
//		else
//		{
//			System.out.println("Not Palindrome");
//		}
		//6. Count Spaces in a String
//		String s ="Java is easy" ;
//		int count=0;
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.charAt(i)==' ')
//			{
//				count++;
//			}
//		}
//		System.out.println(count);
		//7. Count Alphabets, Digits and Special Characters
//		String s="Java123@#";
//		int alpha=0;
//		int digits=0;
//		int charac=0;
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.charAt(i)>'0' && s.charAt(i)<='9')
//			{
//				digits++;
//			}
//			else if(s.charAt(i)=='@'||s.charAt(i)=='#'||s.charAt(i)=='$'||s.charAt(i)=='%')
//			{
//				charac++;
//			}
//			else
//			{
//				alpha++;
//			}
//		}
//		System.out.println("Alphabets:"+alpha);
//		System.out.println("Digits:"+digits);
//		System.out.println("Characters:"+charac);
		//8. Count Occurrence of a Particular Character
//		String s= "programming";
//		char ch = 'g';
//		int count=0;
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.charAt(i)==ch)
//			{
//				count++;
//			}
//		}
//		System.out.println(count);
		//9. Find Duplicate Characters
//		String s="programming";
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.indexOf(s.charAt(i))!=i)
//			{
//				continue;
//			}
//			int count=0;
//			for(int j=0;j<s.length();j++)
//			{
//				if(s.charAt(i)==s.charAt(j))
//				{
//					count++;
//				}
//			}
//			if(count>1)
//			{
//				System.out.print(s.charAt(i)+" ");
//				
//			}
//		}
		//10. Remove Duplicate Characters
//		String s="Programming";
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.indexOf(s.charAt(i))!=i)
//			{
//				continue;
//			}
//			int count=0;
//			for(int j=0;j<s.length();j++)
//			{
//				if(s.charAt(i)!=s.charAt(j))
//				{
//					System.out.print(s.charAt(i));
//					break;
//				}
//			}
//		}
		//11. Find the First Non-Repeated Character
//		String s="swiss";
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.indexOf(s.charAt(i))!=i) {
//				continue;
//			}
//			int count=0;
//			for(int j=0;j<s.length();j++)
//			{
//				if(s.charAt(i)==s.charAt(j))
//				{
//					count++;
//				}
//			}
//			if(count==1)
//			{
//				System.out.println(s.charAt(i));
//				break;
//			}
//		}
		//12. Find the First Repeated Character
//		String s="programming";
//		for(int i=0;i<s.length();i++)
//			{
//				if(s.indexOf(s.charAt(i))!=i) {
//					continue;
//				}
//				int count=0;
//				for(int j=0;j<s.length();j++)
//				{
//					if(s.charAt(i)==s.charAt(j))
//					{
//						count++;
//					}
//				}
//				if(count>1)
//				{
//					System.out.println(s.charAt(i));
//					break;
//				}
//			}
		//13. Find the Longest Word in a Sentence
//		String s="Java is very powerful";
//		String arr[]=s.split(" ");
//		String l="";
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i].length()>l.length())
//			{
//			     l=arr[i];	
//			}
//		}
//		System.out.println(l);
		//14. Count Number of Words in a Sentence
//		String s ="Java is easy to learn";
//		String arr[]=s.split(" ");
//		System.out.println(arr.length);
		//15. Reverse Each Word in a Sentence
//		String s="Java is easy";
//		String arr[]=s.split(" ");
//		for(int i=0;i<arr.length;i++)
//		{
//			String r="";
//			for(int j=arr[i].length()-1;j>=0;j--)
//			{
//				r=r+arr[i].charAt(j);
//			}
//			System.out.print(r+" ");
//		}
		//16. Reverse the Order of Words
		String s="Java is easy";
		String arr[]=s.split(" ");
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
		




	}

}

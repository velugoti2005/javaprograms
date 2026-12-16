package string;

import java.util.Arrays;
import java.util.Scanner;
public class Occurences {
	public static void main(String[] args) {
//		String s="javaEEdeve";
//		int count=0;
//		for(int i=0;i<s.length();i++)
//		{
//			if(s.charAt(i)=='e'||s.charAt(i)=='E')
//			{
//				count++;
//			}
//		}
//		System.out.println(count);
//		String s1="javadev";
//		int count=0;
//		for(int i=0;i<s1.length();i++)
//		{
//			if(s1.charAt(i)=='a'||s1.charAt(i)=='e'||s1.charAt(i)=='i'||s1.charAt(i)=='o'||s1.charAt(i)=='u')
//			{
//				System.out.print(s1.charAt(i));
//				count++;
//				if(i!=s1.length()-2)
//				{
//				System.out.print(",");
//				}
//	
//			}
//		}
//		System.out.println();
//		System.out.println("count:"+count);
//  String Reverse
//		String s="javadev";
//		String r="";
//		for(int i=s.length()-1;i>=0;i--)
//		{
//			char ch = s.charAt(i);
//			 r=r+ch;
//		}
//		System.out.println(r);
//		StringBuilder s = new StringBuilder("javadev");
//		System.out.println(s.reverse());
//		StringBuffer s = new StringBuffer("javadev");
//		System.out.println(s.reverse());
		
		//Palindrome String
//		Scanner in = new Scanner(System.in);
//		String s=in.next();
//		String r="";
//		for(int i=s.length()-1;i>=0;i--)
//		{
//			char ch= s.charAt(i);
//			r=r+ch;
//		}
//		if(s.equalsIgnoreCase(r))
//		{
//			System.out.println("Palindrome");
//		}
//		else
//		{
//			System.out.println("Not a palindrome");
//		}
//		StringBuilder s = new StringBuilder("madam");
//		StringBuilder s1=s;
//		if(s1.equals(s.reverse()))
//		{
//			System.out.println("Palindrome");
//		}
//		else
//		{
//			System.out.println("Not Palindrome");
//		}
//   Counting the words in String
//		String s = "I am a java developer";
//		System.out.println((s.split(" ").length));
		
//		String s="I am a java developer";
//		String arr[]=s.split(" ");
//		System.out.println(arr.length);
		
		//Replacing Characters in String
//		String s="java development";
//		System.out.println(s.replace('e', 'a'));
//  Replacing Substrings
//		String s="java development";
//		System.out.println(s.replace("java", "core java"));
//		System.out.println(s.replaceFirst("java", "core java"));

//   Printing unique elements
//		String s= "javajavajavadevdevdev";
//		String ele ="";
//		for(int i=0;i<s.length();i++)
//		{
//		   char ch = s.charAt(i);
//		   if(ele.indexOf(ch)==-1)
//		   {
//			   ele=ele+ch; 
//		   }
//		}
//		System.out.println(ele);
		
// Removing Space 
//		String s ="java development";
//		System.out.println(s.replace(" ",""));
		
//Removing Capital letters
//           String s="jAvA DeVeloPer";
//           s=s.replace(" ", "");
//           System.out.println(s.replaceAll("[A-Z]" ,""));
		
//Removing Small letters
//		String s="jAvA DeVeloPer";
//		System.out.println(s.replaceAll("[a-z]",""));
		
//Remove vowels
//	    String s="ja123vaDEveloper";
//	    System.out.println(s.replaceAll("[aeiou(a,e,i,o,u,A,E,I,O,U)]", ""));
//Removing Digits
//	  String s="ja123vaDEveloper";
//	  System.out.println(s.replaceAll("[0-9]",""));
		
// Counting Substring Frequency
//		String str1 = "we work to live and live to be happy live"; 
//		String word1 = "live";  
//		String arr[]=str1.split(" ");
//		int count=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i].equals(word1))
//			{
//				count++;
//			}
//		}
//		System.out.println(count);
		
//		Finding the Longest Word  
//		 String s = "I am a java developer";
//		 String arr[]=s.split(" ");
//		 int l=-1;
//		 String s1;
//		 for(int i=0;i<arr.length;i++)
//		 {
//			 if(arr[i].length()>l)
//			 {
//				 l=arr[i].length();
//				 s=arr[i];
//			 }
//		 }
//		 System.out.println(s);	

//counting character frequency
//		String s = "javadev";
//		for(int i=0;i<s.length();i++)
//		{
//			 if (s.indexOf(s.charAt(i)) != i) {
//			        continue;
//			    }
//			int count=0;
//			for(int j=i;j<s.length();j++)
//			{
//				if(s.charAt(i)==s.charAt(j))
//				{
//					count++;
//				}
//			}
//			System.out.println(s.charAt(i)+"-"+count);

// Reverse the words in sentence
//		String s = "I love Java";
//		String arr[]=s.split(" ");
//		for(int i=arr.length-1;i>=0;i--)
//		{
//			System.out.print(arr[i]+" ");
//		}

//Valid Anagram
		String  s= "anagram", t = "nagaram" ; 
		String s1=s.replaceAll("\\s","");
		String s2 = t.replaceAll("\\s", "");
		boolean b=false;
		if(s1.length()!=s2.length())
		{
			System.out.println(b);
		}
		else
		{
		char ch1[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(Arrays.equals(ch1,ch2))
		{
			b=true;
		}
		else
		{
			b=false;
		}
		
		System.out.println(b);
		}


	}
}

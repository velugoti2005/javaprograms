package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class CursorDemo {
	 public static void main(String[] args) {
//		ArrayList<String>lists= new ArrayList<String>();
//		lists.add("java");
//		lists.add("sql");
//		lists.add("python");
//		lists.add("Da");
//		lists.add("javascript");
//		lists.add("ds");
//		System.out.println(lists);
		ArrayList<Integer>listi=new ArrayList<Integer>();
		listi.add(20);
		listi.add(25);
		listi.add(30);
		listi.add(35);
	//	lists.remove("sql");
		listi.remove(Integer.valueOf(35));
		System.out.println(listi);
//		Iterator<String> it=lists.iterator();
//		while(it.hasNext())
//		{
//			if(it.next().startsWith("j"))
//			{
		     //System.out.println(it.next());
//				it.remove();
//			}
//		}
		ListIterator<Integer>it=listi.listIterator();
		System.out.println("forward direction");
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println("backward direction");
		while(it.hasPrevious())
		{
			System.out.println(it.previous());
		}
	}

}

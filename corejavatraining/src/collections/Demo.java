package collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class Demo {
	public static void main(String[] args) {
		ArrayList<Integer>l=new ArrayList<Integer>();
		l.add(10);
		l.add(9);
		l.add(15);
		l.add(25);
		l.add(21);
		System.out.println(l);
		ListIterator<Integer>li=l.listIterator();
		while(li.hasNext())
		{
			Integer s=li.next();
			if(s!= null&& s%3==0)
			{
				li.remove();
				li.add(100);
			}
		}
		System.out.println();
		System.out.println(l);
	}

}

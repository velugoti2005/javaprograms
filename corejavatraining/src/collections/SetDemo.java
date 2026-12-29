package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

public class SetDemo {
	public static void main(String[] args) {
		HashSet<Integer>hs= new HashSet<Integer>();
		hs.add(10);
		hs.add(60);
		hs.add(45);
		hs.add(74);
		hs.add(45);
//		hs.add(null);
//		hs.add(null);
		List<Integer>l=new ArrayList<>(hs);
		System.out.println(l);
		Collections.sort(l);
		System.out.println(l);
		LinkedHashSet<Integer>lhs=new LinkedHashSet<>(l);
		lhs.add(100);
		System.out.println(lhs);
		
		
		
		
	}

}
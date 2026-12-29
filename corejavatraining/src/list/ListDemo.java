package list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
	public static void main(String[] args) {
//		List<Integer>list=new ArrayList<>();
//		//System.out.println(list.size());
//		list.add(100);
//		list.add(50);
//		list.add(70);
//		list.add(65);
//		list.add(100);
//	    list.add(null);
//	    list.add(null);
//		System.out.println(list);
//		System.out.println(list.get(0));
//		list.set(3, null);
//		System.out.println(list);
//		System.out.println(list.remove(6));
//		System.out.println(list);
//		System.out.println(list.isEmpty());
//		System.out.println(list.contains(100));
//	    List<Integer>list1=new ArrayList<>();
//		System.out.println(list1);
//		list1.addAll(list);
//		list1.add(900);
//		System.out.println(list1);
//		list1.remove(6);
//		System.out.println(list1);
//		System.out.println(list1.containsAll(list));
//		System.out.println(list.retainAll(list1));
//		list.clear();
//		System.out.println(list);
//		Integer arr[]=list1.toArray(new Integer[0]);
		List<String> names = new ArrayList<>();

		names.add("Ravi");
		names.add("Anil");
		names.add("Sita");
		names.add("Kiran");

		for(String name : names) {
		    if(name.equals("Sita")) {
		        names.remove(name);
		    }
		}

		System.out.println(names);

	
	}

}

package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {
	public static void main(String[] args) {
		List<Student>list=new ArrayList<>();
		Student s1 = new Student(101,"tom");
		list.add(s1);
		list.add(new Student(100,"sam"));
		list.add(new Student(102,"raj"));
		Collections.sort(list);
		Collections.reverse(list);
		System.out.println(list);
	}

}

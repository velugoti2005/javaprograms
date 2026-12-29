package MAP;
import java.util.*;
public class ArraysDemo {
	public static void main(String[] args) {
		Integer arr[]= {20,10,25,90};
		Arrays.sort(arr);
//		System.out.println(Arrays.toString(arr));
//		int res=Arrays.binarySearch(arr, 20);
//		System.out.println(res);
		List<Integer>list=Arrays.asList(arr);
		list.add(1);
		System.out.println(list);
	}

}

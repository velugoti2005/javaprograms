package MAP;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
//		TreeMap<Integer,String>tm=new TreeMap<Integer,String>();
//		tm.put(101, "sam");
//		tm.put(100, "ram");
//		tm.put(115, "geetha");
//		tm.put(102, "jam");
//		tm.put(104, null);
//		//tm.put(null, "raj");
//		//System.out.println(tm);
//		HashMap<Integer,String>hm= new HashMap<Integer,String>(tm);
//		System.out.println(hm);
		TreeMap<Employee,Integer>tm=new TreeMap<Employee,Integer>(new NameComparator());
		TreeMap<Integer,List<Employee>>tm1=new TreeMap();
		tm.put(new Employee(1,"ram",101), 101);
		tm.put(new Employee(5,"sam",102), 102);
		tm.put(new Employee(3,"jam",101), 101);
		tm.put(new Employee(4,"ram",101), 104);
		tm.put(new Employee(1,"ram",101), 101);
		for(Map.Entry<Employee,Integer>entry:tm.entrySet())
		{
			System.out.println(entry);
		}
	}

}

package MAP;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
	public static void main(String[] args) {
		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		hm.put(101,"sam");
		hm.put(102, "ram");
		hm.put(103, "mahesh");
		hm.put(104, "tharun");
		hm.put(105, "raj");

//		System.out.println(hm.containsKey(101));
//		System.out.println(hm.containsValue("raj"));
		//System.out.println(h);
//      hm.remove(null);
		//System.out.println(hm.keySet());
     	Set<Integer>keys=hm.keySet();
//		System.out.println(keys);
//		Collection<String>values=hm.values();
//		System.out.println(values);
//		System.out.println(hm.get(105));
//		System.out.println(hm.entrySet());
//		for(Integer key:keys)
//		{
//			System.out.println(key+":"+hm.get(key));
//		}
		//System.out.println(hm);
//		for(Map.Entry<Integer,String>entry:hm.entrySet())
//		{
//			//System.out.println(entry);
//			if(entry.getKey()%2==0)
//			{
//			System.out.println(entry.getKey()+":"+entry.getValue());
//			}
//		}
//     	for(Integer key:keys)
//     	{
//     		if(key%2==0)
//     		{
//     		System.out.println(key+":"+hm.get(key));
//     		}
//     	}
//     	for(Map.Entry<Integer,String>entry:hm.entrySet())
//     	{
//     		if(entry.getValue().startsWith("r"))
//     		{
//     			System.out.println(entry.getKey()+":"+entry.getValue());
//     		}
//     	}
		}

}

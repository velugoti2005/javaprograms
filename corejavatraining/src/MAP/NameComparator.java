package MAP;

import java.util.Comparator;

public class NameComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		int res= o1.getName().compareTo(o2.getName());
		if(res==0)
		{
			return o1.getId()-o2.getId();
		}
		return res;
	}

}

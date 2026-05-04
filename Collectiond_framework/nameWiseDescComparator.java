package Collectiond_framework;

import java.util.Comparator;

public class nameWiseDescComparator implements Comparator<cdacStudent>{

	@Override
	public int compare(cdacStudent student1, cdacStudent student2) {
		// TODO Auto-generated method stub
		String name1 = student1.getName();
		String name2 = student2.getName();
		int comparison = name2.compareTo(name1);
		
		return comparison;
	}
	

}

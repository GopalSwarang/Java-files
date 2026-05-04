package Collectiond_framework;

import java.util.Comparator;

public class nameWiseAscComparator implements Comparator<cdacStudent>{

	@Override
	public int compare(cdacStudent student1, cdacStudent student2) {
		// TODO Auto-generated method stub
		String name1 = student1.getName();
		String name2 = student2.getName();
		int comparison = name1.compareTo(name2);
		
		return comparison;
	}
	

}

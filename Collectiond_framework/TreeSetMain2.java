package Collectiond_framework;

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetMain2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Comparator<cdacStudent> asc = new nameWiseAscComparator();
		Comparator<cdacStudent> desc = new nameWiseDescComparator();
		
		SortedSet<cdacStudent> cdacStudents = new TreeSet<>(asc);
		cdacStudent cs1 = new cdacStudent(14, "Nikita");
		cdacStudent cs2 = new cdacStudent(25 , "Uzair");
		cdacStudent cs3 = new cdacStudent(5 , "Aryan");
		cdacStudent cs4 = new cdacStudent(6 , "Eva");
		cdacStudent cs5 = new cdacStudent(16 , "Prabhanshu");
		
		cdacStudents.add(cs1);
		cdacStudents.add(cs2);
		cdacStudents.add(cs3);
		cdacStudents.add(cs4);
		cdacStudents.add(cs5);
		
		for(cdacStudent student : cdacStudents)
			System.out.println(student);
		
		System.out.println("===========================================================");
	}

}



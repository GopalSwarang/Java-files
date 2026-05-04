package Collectiond_framework;

import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SortedSet<String> cdacStudents = new TreeSet<>();
		cdacStudents.add("Vaishnavi");
		cdacStudents.add("Khushi");
		cdacStudents.add("Praful");
		cdacStudents.add("Pranav");
		cdacStudents.add("Saniya");
		
		for(Object obj : cdacStudents) {
			System.out.println(obj);
		}
	}

}

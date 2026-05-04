package Collectiond_framework;

import java.util.HashSet;
import java.util.Set;

public class HashSetMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> countries = new HashSet<String>();
		countries.add("India");
		countries.add("USA");
		countries.add("Japan");
		countries.add("Chaina");
		countries.add("France");
		countries.add("India");

		
		for(String country : countries) {
			System.out.println(country);
		}
		System.out.println();
	}

}

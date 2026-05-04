package Collectiond_framework;

import java.util.HashSet;
import java.util.Set;

public class HashSetMain2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Country> countries = new HashSet<Country>();
		Country ind = new Country();
		Country us = new Country("USA", "Washington");
		Country jpn = new Country("Japan", "Tokyo");
		Country fra = new Country("France", "Paris");
		Country ger = new Country("Germany", "Berlin");
		Country ind2 = new Country();
		
		countries.add(ind);
		countries.add(us);
		countries.add(jpn);
		countries.add(fra);
		countries.add(ger);
		countries.add(ind2);

			
		for (Country ctr : countries) {
			System.out.println(ctr);
		}
		
	}

}

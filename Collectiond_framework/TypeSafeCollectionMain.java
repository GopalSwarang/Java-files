package Collectiond_framework;

import java.util.ArrayList;
import java.util.List;

public class TypeSafeCollectionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> names = new ArrayList<>();
		names.add("Vighnesh");
		names.add("Mukund");
		names.add("Akanksha");
		names.add("Sejal");
		names.add("Mayur");
		
		for(String name : names) {
			
			System.out.println(name.toUpperCase());
		}
	}
}

package Collectiond_framework;

import java.util.ArrayList;
import java.util.List;

public class TypeUnsafeCollectionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List names = new ArrayList();
		names.add("Vighnesh");
		names.add("Mukund");
		names.add("Akanksha");
		names.add("Sejal");
		names.add(100);
		
		for(Object obj:names) {
			String name = (String)obj;
			System.out.println(name.toUpperCase());
		}
	}
}

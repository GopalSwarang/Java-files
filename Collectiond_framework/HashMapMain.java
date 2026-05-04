package Collectiond_framework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapMain {

	public static void main(String[] args) {
		Map<Integer, String> students = new HashMap<>();
		students.put(4, "Shahdab");
		students.put(9, "Jaydeep");
		students.put(13, "Mukund");
		students.put(20, "Rohit");
		students.put(24, "Shardul");
		
		//fetching entries from this map
		
		Set<Map.Entry<Integer, String>> allEntries = students.entrySet();
		
		for(Map.Entry<Integer, String> currentEntry: allEntries) {
			Integer prnNo = currentEntry.getKey();
			String name = currentEntry.getValue();
			System.out.println("PRN No : " + prnNo + " Name : " + name);
			
		}
			
		System.out.println("=============================================");
			
			//fetching keys from map and then values accordingly
		
		Set<Integer>keys =students.keySet();
		for(Integer key : keys) {
			String value = students.get(key);
			System.out.println("Key : " +key+ "  Value : "+value);
		}
		
		System.out.println("=============================================");
		
		//fetching values directly 
		
		Collection<String> allValues = students.values();
		for(String value : allValues) {
			System.out.println(value);
		}
		
		System.out.println("===================================================");
		
		students.put(4, "shubham");
		System.out.println();
		for(Map.Entry<Integer, String> currentEntry: allEntries) {
			Integer prnNo = currentEntry.getKey();
			String name = currentEntry.getValue();
			System.out.println("PRN No : " + prnNo + " Name : " + name);
		}
		System.out.println("===================================================");
		
		
		

	}

}

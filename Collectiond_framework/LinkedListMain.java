package Collectiond_framework;

import java.util.LinkedList;

public class LinkedListMain {

	public static void main(String[] args) {
		LinkedList dataValues = new LinkedList();
		for(int x=1;x<=10;x++) {
			dataValues.add(x);                                                                     
		}
		for(Object data : dataValues) {
			System.out.println(data);
		}
		System.out.println("===================addFirst================================");
		dataValues.addFirst(5);
		for(Object data : dataValues) {
			System.out.println(data);
		}
		System.out.println("===================removeFirst================================");
		dataValues.removeFirst();
		for(Object data : dataValues) {
			System.out.println(data);
		}
		System.out.println("===================getFirst================================");
		
			System.out.println(dataValues.getFirst());
		
		System.out.println("===================getLast================================");
		                                                                                                                                    
		System.out.println(dataValues.getLast());	}

}

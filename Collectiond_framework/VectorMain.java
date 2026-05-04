package Collectiond_framework;

import java.util.Vector;

public class VectorMain {

	public static void main(String[] args) {
		Vector dataValues = new Vector();
		System.out.println("Current Size = " + dataValues.size());
		System.out.println("Current Capacity = " + dataValues.capacity());
		
		for(int x=1;x<=10;x++) {
			dataValues.add(x);
		}
		System.out.println("Current Size = " + dataValues.size());
		System.out.println("current Capacity = " + dataValues.capacity());
		System.out.println("==========================================================");
		
		dataValues.add(5);
		System.out.println("Current Size = " + dataValues.size());
		System.out.println("current Capacity = " + dataValues.capacity());
		
	}

}

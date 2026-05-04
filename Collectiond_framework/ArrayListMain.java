package Collectiond_framework;

import java.util.ArrayList;

public class ArrayListMain {

	public static void main(String[] args) {
		ArrayList dataValues = new ArrayList();
		for(int x=1;x<=10;x++) {
			dataValues.add(x);
		}
		for(Object data : dataValues) {
			System.out.println(data);
		}
		System.out.println("===================================================");
		dataValues.add(5);
		for(Object data : dataValues) {
			System.out.println(data);
		}
	}

}

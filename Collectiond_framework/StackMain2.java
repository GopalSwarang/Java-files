package Collectiond_framework;

import java.util.Stack;

import io_programming.SocialMedia;

public class StackMain2 {

	public static void main(String[] args) {
		Stack dataValues = new Stack();
		dataValues.push(100);
		dataValues.push(200);
		dataValues.push(300);
		dataValues.push(400);
		dataValues.push(500);
		
		
		for(Object data : dataValues)
			System.out.println(data);
		System.out.println("Current size : " + dataValues.size());
		System.out.println("===============================================================");
		Object popppedObject = dataValues.pop();
		System.out.println("Popped Object = "+ popppedObject);
		System.out.println("Current size : " + dataValues.size());
		System.out.println("===============================================================");
		
		Object peekObject = dataValues.peek();
		System.out.println("Peeked Object = "+ peekObject);
		System.out.println("Current size : " + dataValues.size());
		

		
	}

}

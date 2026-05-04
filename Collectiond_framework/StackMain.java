package Collectiond_framework;

import java.util.Stack;

import io_programming.SocialMedia;

public class StackMain {

	public static void main(String[] args) {
		Stack dataValues = new Stack();
		dataValues.add("Welcome to Collection");
		dataValues.add(true);
		int age = 23;
		dataValues.add(age);//Auto-Boxing
		SocialMedia media = new SocialMedia("Instagram", 202520);
		dataValues.add(media);
		dataValues.add("i am somewhere in between");
		
		int stackSize =dataValues.size();
		for(int index =0; index < stackSize;index++) {
			Object data =dataValues.get(index);
			System.out.println(data);
			
		}
		System.out.println("================================================");
		for(Object data: dataValues) {
			System.out.println(data);

		}
	}

}

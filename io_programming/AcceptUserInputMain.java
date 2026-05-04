package io_programming;

import java.io.InputStream;
import java.util.Scanner;

public class AcceptUserInputMain {

	public static void main(String[] args) {
		// Obtaining an InputStream specific to input device
		InputStream keyboard = System.in;
		try(
				Scanner scr = new Scanner(keyboard);
			){
			System.out.println("Enter Your Full Name : ");
			String fullName=scr.nextLine();
			System.out.println("Enter Your Height (cm) : ");
			int height = scr.nextInt();
			System.out.println("Enter Your weight (kg) : ");
			float weight = scr.nextFloat();
			System.out.println(fullName);
			System.out.println(height);
			System.out.println(weight);
			
		}
		catch (Exception ex) {
			// TODO: handle exception
			ex.printStackTrace();
		}
		

	}

}

package io_programming;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileReadMain3 {

	public static void main(String[] args) {
		// A program to read data from file and print it
		String filePath="./src/io_programming/Assets/Instructions.txt";
		
		
		
		
		try(
				FileInputStream fin = new FileInputStream(filePath);
				BufferedInputStream bin = new BufferedInputStream(fin)
				){
			
			
			while(true) {										//stream is in use
				int charValue = bin.read();
				if(charValue ==-1)
					break;
				char ch =(char)charValue;
				System.out.print(ch);
				
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

}

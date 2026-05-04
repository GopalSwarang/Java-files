package io_programming;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileReadMain {

	public static void main(String[] args) {
		// A program to read data from file and print it
		String filePath="./src/io_programming/Assets/Instructions.txt";
		FileInputStream fin = null;
		
		
		
		try {
			fin= new FileInputStream(filePath); 				//stream is open
			
			while(true) {										//stream is in use
				int charValue = fin.read();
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
		finally {
			try {
				fin.close();									//stream is close
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		

	}

}

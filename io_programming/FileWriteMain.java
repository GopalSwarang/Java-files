package io_programming;

import java.io.FileOutputStream;
import java.util.concurrent.ExecutionException;

public class FileWriteMain {

	public static void main(String[] args) {
		// A program to write the data into the file
		String filePath="./src/io_programming/Assets/Oath.txt";
		String ourOath = """
				7.If we will come late
				""";
		
		try (FileOutputStream fout = new FileOutputStream(filePath,true)){
			byte[] data = ourOath.getBytes();
			fout.write(data);
			System.out.println("Data is written to file  ");
		}
		catch(Exception ex) {
			ex.printStackTrace();
			
		}
	}

}

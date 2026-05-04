package io_programming;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandomAccessFileMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String filePath="./src/io_programming/Assets/Instructions.txt";
		
		try(RandomAccessFile rf = new RandomAccessFile(filePath, "r")){
			
			long size =rf.length();
			long midPosition =size/2;
			rf.seek(midPosition);
			
			while(true) {										//stream is in use
				int charValue = rf.read();
				if(charValue ==-1)
					break;
				char ch =(char)charValue;
				System.out.print(ch);
		} 
		}
		catch (Exception ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		
	}

}

package io_programming;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationMain {
	public static void main(String[] args) {
		String filePath="./src/io_programming/Assets/Social_Media.txt";
		
		try(
				FileOutputStream fout=new FileOutputStream(filePath);
				ObjectOutputStream out=new ObjectOutputStream(fout);
			)
		{
			SocialMedia sm = new SocialMedia("FaceBook", 15000000);
			out.writeObject(sm);
			System.out.println("Object Seriallized");
		}catch(Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

		
}	


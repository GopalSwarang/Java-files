package io_programming;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializationMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String filePath="./src/io_programming/Assets/Social_Media.txt";
		try(
				FileInputStream fin = new FileInputStream(filePath);
				ObjectInputStream in =new ObjectInputStream(fin);
				
		){
			Object loadedObject= in.readObject();
			System.out.println(loadedObject);
			SocialMedia media=(SocialMedia) loadedObject;
			System.out.println(media.getName());
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}


package io_programming;

import java.io.File;

public class FileMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String path1="./src/io_programming/Assets/Instructions.txt";
		String path2="./src/io_programming/Assets";
		String path3="./src/io_programming/Assets/new_Instructions.txt";
		
		File file1=new File(path1);
		File file2=new File(path2);
		File file3=new File(path3);
		
		System.out.println("=========exists()=============");
		System.out.println(file1.exists());
		System.out.println(file2.exists());
		System.out.println(file3.exists());
		System.out.println("===========isFile()===========");
		System.out.println(file1.isFile());
		System.out.println(file2.isFile());
		System.out.println(file3.isFile());
		System.out.println("===========isDirectory()===========");
		System.out.println(file1.isDirectory());
		System.out.println(file2.isDirectory());
		System.out.println(file3.isDirectory());
		System.out.println("==========mkdir()============");
		System.out.println(file1.mkdir());
		System.out.println(file2.mkdir());
		System.out.println(file3.mkdir());
		System.out.println("==========createNewFile============");
		
		
		
		

		
		
	}

}

package Collectiond_framework;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Properties winProps = new Properties();
		String filePath = "./src/Collectiond_framework/config/window.properties";
		
		try(
				FileInputStream fin= new FileInputStream(filePath)
				){
			winProps.load(fin);
			String nameOfApp = winProps.getProperty("appName");
			String fontOfApp = winProps.getProperty("fontFace");
			String sizeOfApp = winProps.getProperty("fontSize");
			
			System.out.println(nameOfApp);
			System.out.println(fontOfApp);
			System.out.println(sizeOfApp);


			
			
		}catch (Exception ex) {
			// TODO: handle exception
			ex.printStackTrace();
		}
	}

}

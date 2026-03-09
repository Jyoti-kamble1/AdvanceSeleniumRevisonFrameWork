package PropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileDemo {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		//1. java representation of file 
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\cd.properties");
		
		//2.load all keys
		Properties pobj= new Properties();
		pobj.load(fis);
		
		System.out.println(pobj.getProperty("url"));
		System.out.println(pobj.getProperty("username"));
	}

}

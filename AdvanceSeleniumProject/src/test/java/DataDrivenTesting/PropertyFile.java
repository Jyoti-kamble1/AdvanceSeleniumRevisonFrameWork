package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFile {

	public static void main(String[] args) throws IOException 
	{
		// geting data from properties file
		//1. create java representasion object of file
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\LoginCd.properties");
		//2.create properties class object
		Properties pobj = new Properties();
		//3.load the data from properties file
		pobj.load(fis);
		//4.by useing pobj.getProperty we can access the data
		System.out.println(pobj.getProperty("browser"));
		System.out.println(pobj.getProperty("url"));
		System.out.println(pobj.getProperty("username"));
		System.out.println(pobj.getProperty("password"));
	}

}

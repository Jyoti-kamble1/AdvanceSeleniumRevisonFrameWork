package DataDrivenTesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadDataFromJSON {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException 
	{
		// TODO Auto-generated method stub
		JSONParser jp=new JSONParser();
		Object obj = jp.parse(new FileReader("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\cd.json"));
		
		JSONObject map= (JSONObject)obj;
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		String b=map.get("browser").toString();
		String url=map.get("url").toString();
		
		WebDriver driver =null;
		if(b.equals("chrome"))
			driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	

	}

}

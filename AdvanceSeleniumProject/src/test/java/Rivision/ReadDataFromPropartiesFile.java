package Rivision;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadDataFromPropartiesFile {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\LoginCd.properties");
		Properties obj=new Properties();
		obj.load(fis);
		
		System.out.println(obj.getProperty("browser"));
		String BROWSER=obj.getProperty("browser");
		String URL=obj.getProperty("url");
		String USERNAME=obj.getProperty("username");
		String PASSWORD=obj.getProperty("password");
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submit")).click();
		WebElement msg = driver.findElement(By.id("error"));
		
		obj.setProperty("zoputput", msg.getText());
		obj.remove("output");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\LoginCd.properties");
		obj.store(fos, "comment added");
		fis.close();
		fos.close();
		System.out.println("read and write opration completed");
		
	}

}

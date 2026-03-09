package Rivision;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CmdLine {
@Test
	public  void cmdLine() 
	{
		String BROWSER=System.getProperty("browser");
		WebDriver driver=null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		String URL =System.getProperty("url");
		driver.get(URL);
		
	}

}

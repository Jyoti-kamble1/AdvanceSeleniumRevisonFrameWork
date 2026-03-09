package Pack_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CrossBrowser 
{	
	WebDriver driver =null;
			
		@Test
		public void crossBrowser(XmlTest test)
		{
			String BROWSER =test.getParameter("browser");
			if(BROWSER.equals("chrome"))
			{
				driver=new ChromeDriver();
				driver.get("https://www.amazon.in/");
			}
			if(BROWSER.equals("firefox"))
			{
				driver=new FirefoxDriver();
				driver.get("https://www.amazon.in/");
			}
		}
}


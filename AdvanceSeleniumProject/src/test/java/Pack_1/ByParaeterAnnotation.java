package Pack_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ByParaeterAnnotation 
{
	WebDriver driver = null;
	@Parameters("browser")
	@BeforeTest
	public void LounchBrowswer(String browser)
	{
		if(browser.equals("chrome"))
				{
					driver=new ChromeDriver();
				}
		if(browser.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
	}
	@Test
	public void test1()
	{
		driver.get("https://www.flipkart.com/");
	}
	

}

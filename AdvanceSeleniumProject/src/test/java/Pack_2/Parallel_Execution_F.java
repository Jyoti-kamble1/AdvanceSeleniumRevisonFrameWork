package Pack_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel_Execution_F 
{
	@Test
	public void testF()
	{
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	}
	
	

}

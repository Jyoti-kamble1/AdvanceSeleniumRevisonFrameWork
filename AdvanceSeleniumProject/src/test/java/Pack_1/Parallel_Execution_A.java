package Pack_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel_Execution_A 
{
	@Test
	public void testF()
	{
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
	}
	
	

}

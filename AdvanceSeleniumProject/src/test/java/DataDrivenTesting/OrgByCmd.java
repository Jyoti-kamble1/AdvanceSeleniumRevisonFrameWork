package DataDrivenTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrgByCmd {

	@Test
	public void orgcmd()
	{
		String BROWSER=System.getProperty("browser");
		String URL=System.getProperty("url");
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		driver.get(URL);
	}

}

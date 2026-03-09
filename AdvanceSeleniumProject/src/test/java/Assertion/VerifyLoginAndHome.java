package Assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class VerifyLoginAndHome 
{
	WebDriver driver = null;
	@Test
	public void verifyHomePage()
	{
		System.out.println("----------test start---------------");
	driver=new ChromeDriver();
	driver.get("http://49.249.28.218:8888/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.id("submitButton")).click();
	
	String title=driver.getTitle();	
	
	boolean status = title.contains("Home");
	Assert.assertEquals(status,true);
	
	System.out.println(title);
	driver.close();

	System.out.println("----------test end---------------");
	}
	@Test
	public void verifyLogo()
	{
		System.out.println("----------test start---------------");
	driver=new ChromeDriver();
	driver.get("http://49.249.28.218:8888/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.id("submitButton")).click();
	System.out.println("Logo");
	
	boolean logo=driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isDisplayed();
	
	SoftAssert sa= new SoftAssert();
	sa.assertEquals(logo, false);
			
	driver.close();

	System.out.println("----------test end---------------");
	}

}

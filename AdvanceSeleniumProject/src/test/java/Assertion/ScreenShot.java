package Assertion;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class ScreenShot {

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		TakesScreenshot tk=(TakesScreenshot)driver;
		java.io.File scr=tk.getScreenshotAs(OutputType.FILE);
		File target=new File("./ScreenShot/homePage.png");
		
		org.openqa.selenium.io.FileHandler.copy(scr, target);
		
		
	}

}

package Practice.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrganizationTest {

	public static void main(String[] args) throws IOException 
	{
		String path="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\orgCD.properties";
		FileInputStream fis = new FileInputStream(path);
		Properties p=new Properties();
		p.load(fis);
		
		String BROWSER=p.getProperty("browser");
		String 	URL=p.getProperty("url");
		String USERNAME=p.getProperty("username");
		String PASSWORD=p.getProperty("password");
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);;
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);;
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.xpath("//td[@align='center']/a[contains(text(),'Organizations')]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		System.out.println("org create");
		
		int rnum=(int)(Math.random()*100);
		String xlsPath="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\orgTD.xlsx";
		FileInputStream xfio=new FileInputStream(xlsPath);
		Workbook wb = WorkbookFactory.create(xfio);
		Sheet sh=wb.getSheet("Sheet1");
		Row row=sh.getRow(1);
		org.apache.poi.ss.usermodel.Cell cell = row.getCell(2);
		String orgName = cell.getStringCellValue();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName+rnum);
		driver.findElement(By.xpath("//textarea[@class='detailedViewTextBoxOn']")).sendKeys("MUM");
		//driver.findElement(By.xpath("(//input[@class='crmbutton small save'])[1]")).click();
		WebElement hederText = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		if(hederText.getText().contains(orgName))
		{
			System.out.println(orgName+"is created --> PASS");
		}
		else {
			System.out.println(orgName+"is not created --> Fail");
		}
	   	String actOrgName = driver.findElement(By.xpath("//span[@id=\"dtlview_Organization Name\"]")).getText();
	   	if(actOrgName.equals(orgName))
	   	{
	   		System.out.println(actOrgName+"is created");
	   	}
		//driver.close();
		
	}

}

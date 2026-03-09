package Rivision;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class orgXls {

	public static void main(String[] args) throws IOException 
	{
		//Comman data from properties
		String path ="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\orgCD.properties";
		FileInputStream fis = new FileInputStream(path);
		Properties p=new Properties();
		p.load(fis);
		//store data in variable
		String BROWSER=p.getProperty("browser");
		String URL=p.getProperty("url");
		String USERNAME=p.getProperty("username");
		String PASSWORD=p.getProperty("password");
		//test data fron xls file
		String xlspath="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\orgTD.xlsx";
		FileInputStream xlsfis = new FileInputStream(xlspath);
		Workbook wb = WorkbookFactory.create(xlsfis);
		Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
		Cell cel = row.getCell(0);
		String org_name = cel.getStringCellValue();
		System.out.println(org_name);
		
		//Random rnum = new Random();
		//int num = rnum.nextInt(10);
		//System.out.println(num);
		long rnum=System.currentTimeMillis();
		
		//cross browser testing
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		//selenium script
		driver.manage().window().maximize();
		driver.get(URL);
		
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		driver.findElement(By.xpath("//a[text()='Organizations']/parent::td[@class='tabUnSelected']")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(org_name+rnum);
		
	driver.findElement(By.xpath("(//input[@value='  Save  '])[1]")).click();
	}

}

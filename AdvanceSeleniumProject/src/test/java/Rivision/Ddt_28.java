package Rivision;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Ddt_28 {

	public static void main(String[] args) throws IOException, ParseException
	{
		String path="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\vtigerCD.properties";
		String jsonPath="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\vtigerCD.json";
		String excelPath="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Properties pobj = new Properties();
		pobj.load(fis);
		System.out.println("PROPERTIES-->"+pobj.getProperty("browser"));
		pobj.setProperty("browser", "firefox");
		pobj.remove("testing");
		FileOutputStream fos = new FileOutputStream(path);
		pobj.store(fos, "comment");
		
		FileInputStream Xfis = new FileInputStream(excelPath);
		Workbook wb =WorkbookFactory.create(Xfis);
		Sheet sh = wb.getSheet("Sheet1");
		System.out.println("EXCEL-->"+sh.getRow(0).getCell(1));
		
		
		JSONParser jp = new JSONParser();
		Object obj=jp.parse(new FileReader(jsonPath));
		JSONObject map=(JSONObject)obj;
		System.out.println("JSON--->"+map.get("username"));
		
		
		
		
		
		fos.close();
		fis.close();
		System.out.println("----------------------");
	}

}

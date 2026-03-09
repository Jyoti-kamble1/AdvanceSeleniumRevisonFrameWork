package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class XlsFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		//1. create java representation object of xls file 
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		
		//2.open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//3.get sheet from workbook
		Sheet sh = wb.getSheet("Sheet1");
		
		//4.get row form workbook
		Row row = sh.getRow(1);
		
		//5.get cell from workbook
		Cell cel = row.getCell(1);
		Cell cel1=row.getCell(0);
		System.out.println("Brand-->"+cel1+"   product-->"+cel);
		

	}

}

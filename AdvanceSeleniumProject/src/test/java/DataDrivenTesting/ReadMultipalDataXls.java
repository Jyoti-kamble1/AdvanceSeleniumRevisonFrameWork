package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipalDataXls {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		//1. create java representations object 
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		
		//open file in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//get control of sheet
		Sheet sh = wb.getSheet("Sheet1");
		for(int i=0;i<=sh.getLastRowNum();i++)
		{
		//get control of row
		Row row = sh.getRow(i);
		//get cell
		 Cell cel = row.getCell(0);
		
		 Cell cel1=row.getCell(1);
		 System.out.println(cel+"  "+cel1);
		}
		

	}

}

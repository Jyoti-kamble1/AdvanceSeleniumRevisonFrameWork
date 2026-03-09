package Rivision;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class XlsFileOperation {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("Sheet1");
		for(int i=0;i<=sh.getLastRowNum();i++)
		{
		Row row = sh.getRow(i);
		Cell cel0 = row.getCell(0);
		Cell cel1 = row.getCell(1);
		Cell cel2 = row.getCell(2);
		
		System.out.println(cel0+"   "+cel1+"  "+cel2);
		}
	}

}

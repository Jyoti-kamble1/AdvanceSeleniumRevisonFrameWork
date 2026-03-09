package Rivision;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackToXls {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		
		Row row = sh.getRow(21);
		if(row==null)
		{
			row=sh.createRow(21);
		}
		
		Cell cel = row.getCell(0);
		if(cel==null)
		{
			cel=row.createCell(0);
		}
		cel.setCellValue("tc_20");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		wb.write(fos);
		
		wb.close();
		fis.close();
		fos.close();
		
		System.out.println("Successful");
	}

}

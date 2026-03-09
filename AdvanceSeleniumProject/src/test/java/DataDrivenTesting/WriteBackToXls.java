package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackToXls 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		String path="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		
		//get or create row
		Row row = sh.getRow(2);
		if(row==null)
		{
			row=sh.createRow(2);
		}

		//get or create cell
		Cell cel = row.getCell(0);
		if(cel==null)
		{
			cel=row.createCell(0);
		}
		
		cel.setCellValue("d");
		FileOutputStream fos=new FileOutputStream(path);
		wb.write(fos);
		wb.close();
		System.out.println("=======================================");
		
	}
}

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

public class WritingbackToXls 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
	
	String path ="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\orgTD.xlsx";
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	
	for(int i=0;i<=10;i++)
	{
		int rnum=(int)(Math.random()*10);
		System.out.println(rnum);
		
	Row row = sh.getRow(i);
	if(row==null)
	{
		row=sh.createRow(i);
	}
	Cell cel=row.getCell(0);
	if(cel==null)
	{
		cel=row.createCell(0);
	}
	cel.setCellValue("facebook_"+rnum);
	}
	FileOutputStream fos = new FileOutputStream(path);
	wb.write(fos);
	System.out.println("done");

	}
}

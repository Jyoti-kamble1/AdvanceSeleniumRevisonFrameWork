package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.ss.usermodel.*;

public class RandomNumForXls {

	public static void main(String[] args) throws  IOException 
	{
		String path="C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\randomNumber.xlsx";
		
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		
		Random rn=new Random();
		
		for(int i=0;i<=10;i++)
		{
			Row row = sh.getRow(i);
			
			if(row==null)
			{
				row=sh.createRow(i);
			}
			
			Cell cel = row.getCell(0);
			if(cel==null)
			{
				cel=row.createCell(0);
			}
			int random = rn.nextInt(10);
			cel.setCellValue("jyoti_" + random);	
		}
		
		FileOutputStream fos = new FileOutputStream(path);
		wb.write(fos);
		
		wb.close();
		fis.close();
		fos.close();
		
		
		System.out.println("=======================================");

	}

}

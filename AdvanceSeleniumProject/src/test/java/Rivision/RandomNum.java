package Rivision;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class RandomNum {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		Random rd=new Random();
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\randomNumber.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("Sheet1");
		
		for(int i=0;i<=10;i++)
		{
			
			Row row = sh.getRow(i);
			if(row==null)
			{
				row=sh.createRow(i);
			}
			Cell cell=row.getCell(0);
			if(cell==null)
			{
				cell=row.createCell(0);
			}
			int rdnum= rd.nextInt(10);
			//System.out.println(rdnum);
			cell.setCellValue(rdnum);
		}
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\randomNumber.xlsx");
		wb.write(fos);
		
		wb.close();
		System.out.println("Done");

	}

}

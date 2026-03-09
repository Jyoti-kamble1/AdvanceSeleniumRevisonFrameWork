package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataXlsByCondition 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");

		boolean flag = false;
		
		String data1="";
		String data2="";
		String data3="";
		String Expected_val="tc_06";
		
		for(int i=0;i<=sh.getLastRowNum();i++)
		{
			 String act_data = sh.getRow(i).getCell(0).toString();
			 if(Expected_val.equals(act_data))
			 {
				 flag=true;
				 data1 = sh.getRow(i).getCell(0).toString();
				 data2 = sh.getRow(i).getCell(1).toString();
				 data3 = sh.getRow(i).getCell(2).toString();
			 }
		}
		
		if(flag==true)
		{
			System.out.println(data1+"   "+data2+"   "+data3);	
		}else
		{
			System.out.println(Expected_val+"    not avilable");
		}
	}
}
